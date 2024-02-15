package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.general.CiudadService;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(value = "/ciudad")
public class CiudadController {

    private final CiudadService service;

    public CiudadController(CiudadService service) {
        this.service = service;
    }

    @GetMapping(value = Constants.App.VERSION + "/departamento/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<RespuestasDto> getAllByCiudad(@PathVariable(name="id") String departamento){
        return service.getAllByDepartamento(departamento);
    }
    @GetMapping(value = Constants.App.VERSION + "/all", produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<RespuestasDto> getAllByCiudad(){
        return service.getAllByCiudad();
    }
}
