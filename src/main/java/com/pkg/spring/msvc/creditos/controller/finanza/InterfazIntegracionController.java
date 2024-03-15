package com.pkg.spring.msvc.creditos.controller.finanza;


import com.pkg.spring.msvc.creditos.dto.finanza.DatosPagoCuotaDto;
import com.pkg.spring.msvc.creditos.dto.finanza.InterfazIntegracionDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.services.finanza.InterfazIntegracionService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(path = "/siigo")
@RequiredArgsConstructor
public class InterfazIntegracionController {
    private final InterfazIntegracionService service;


    @GetMapping(Constants.App.VERSION + "/get-interfaz")
    private ResponseEntity<RespuestasDto> getInterfaz() {
        return service.getAll();
    }


    @PostMapping(Constants.App.VERSION + "/save")
    private ResponseEntity<RespuestasDto> guardar(@Valid @RequestBody InterfazIntegracionDto item,
                                                 @RequestAttribute("usuario") JwtUsuario user,
                                                 BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.save(item,user);
    }


    @GetMapping(Constants.App.VERSION + "/get-info-integracion")
    private ResponseEntity<RespuestasDto> getIntegracion(@RequestParam String tipo,
                                                         @RequestAttribute("usuario") JwtUsuario user) {
        return service.getInfoIntegracion(tipo,user);
    }


}
