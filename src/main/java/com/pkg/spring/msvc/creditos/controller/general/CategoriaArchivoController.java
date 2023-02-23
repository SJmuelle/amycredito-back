package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.CategoriaArchivo;
import com.pkg.spring.msvc.creditos.services.general.CategoriaArchivoService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/categoria-archivo")
public class CategoriaArchivoController {
    @Autowired
    private CategoriaArchivoService service;


    @GetMapping
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping("/{id}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("id") Long id){
        return service.getById(id);
    }
    @PostMapping("/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody CategoriaArchivo item, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.save(item);
    }
    @PutMapping("/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody CategoriaArchivo item, @PathVariable("id") Long id, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.update(item,id);
    }
}
