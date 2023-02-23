package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.general.CiudadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/ciudad")
public class CiudadController {
    @Autowired
    private CiudadService service;

    @GetMapping("/departamento/{id}")
    public ResponseEntity<RespuestasDto> getAllByDepartamento(@PathVariable(name="id") String departamento){
        return service.getAllByDepartamento(departamento);
    }
}
