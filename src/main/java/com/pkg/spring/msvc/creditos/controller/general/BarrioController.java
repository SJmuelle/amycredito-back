package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.general.BarrioService;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(value = "/barrio")
public class BarrioController {
    private final BarrioService service;
    public BarrioController(BarrioService service) {
        this.service = service;
    }

    @GetMapping(value = Constants.App.VERSION + "/ciudad/{id}", produces = {MediaType.APPLICATION_JSON_VALUE})
    public ResponseEntity<RespuestasDto> getAllByCiudad(@PathVariable(name="id") String ciudad){
        return service.getAllByCiudad(ciudad);
    }
}
