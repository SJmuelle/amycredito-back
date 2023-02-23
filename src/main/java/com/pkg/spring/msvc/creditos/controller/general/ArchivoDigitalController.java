package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.services.general.ArchivoDigitalService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/archivo-digital")
public class ArchivoDigitalController {
    @Autowired
    private ArchivoDigitalService service;


    @GetMapping
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("id") Long id){
        return service.getById(id);
    }

    @PostMapping("/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody ArchivoDigital archivoDigital, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.save(archivoDigital);
    }
    @PutMapping("/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody ArchivoDigital archivoDigital, @PathVariable("id") Long id, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.update(archivoDigital,id);
    }
}
