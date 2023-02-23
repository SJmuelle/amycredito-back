package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import com.pkg.spring.msvc.creditos.services.general.LineaNegocioService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@CrossOrigin("*")
@RestController
@RequestMapping("/linea-negocio")
public class LineaNegocioController {
    @Autowired
    private LineaNegocioService service;


    @GetMapping(Constants.App.VERSION + "/")
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping(Constants.App.VERSION + "/{id}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("id") Long id){
        return service.getById(id);
    }

    @PostMapping(Constants.App.VERSION + "/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody LineaNegocio item, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.save(item);
    }

    @PutMapping(Constants.App.VERSION + "/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody LineaNegocio item, @PathVariable("id") Long id, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.update(item,id);
    }
}
