package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.general.TipoFormulaService;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/tipo-formula")
public class TipoFormulaController {
    private final TipoFormulaService service;

    public TipoFormulaController(TipoFormulaService service) {
        this.service = service;
    }

    @GetMapping(Constants.App.VERSION + "/all")
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping(Constants.App.VERSION + "/get-id/{id}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("id") String id){
        return service.getById(id);
    }

}
