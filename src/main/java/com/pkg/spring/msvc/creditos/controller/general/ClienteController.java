package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.credit.StepDatosBasicoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.services.general.ClienteService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/cliente")
public class ClienteController {
    private final ClienteService services;

    public ClienteController(ClienteService services) {
        this.services = services;
    }

    @PostMapping(Constants.App.VERSION + "/save")
        private ResponseEntity<RespuestasDto> save(@Valid @RequestBody  StepDatosBasicoDto datosBasico,
                                                   @RequestAttribute("usuario") JwtUsuario user,
                                               BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return services.saveCliente(datosBasico,user);
    }
    @GetMapping(Constants.App.VERSION+"/info-cliente/{id}")
    private ResponseEntity<RespuestasDto> getById(@PathVariable("id") String identificacion){
        return services.getById(identificacion);
    }
}
