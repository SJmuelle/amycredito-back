package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Generica;
import com.pkg.spring.msvc.creditos.services.general.GenericaService;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/generic")
public class GenericaController {

    @Autowired
    private GenericaService service;

    //@GetMapping("/v1/amycredito/cargue-inicial")
    @GetMapping(Constants.App.VERSION + "/{api}/{entidad}")
    private ResponseEntity<RespuestasDto> save(@PathVariable("api") String api,@PathVariable("entidad") String entidad){
        return service.getAllCargueInicial(api,entidad);
    }
}
