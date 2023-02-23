package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.credit.StepDatosBasicoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.general.ClienteService;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/cliente")
public class ClienteController {
    @Autowired
    private ClienteService services;

    @PostMapping(Constants.App.VERSION + "/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody  StepDatosBasicoDto datosBasico){
        return services.saveCliente(datosBasico);
    }
    @GetMapping(Constants.App.VERSION+"/info-cliente/{id}")
    private ResponseEntity<RespuestasDto> getById(@PathVariable("id") String identificacion){
        return services.getById(identificacion);
    }
}
