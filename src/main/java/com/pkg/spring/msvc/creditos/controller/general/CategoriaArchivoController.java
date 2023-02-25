package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.CategoriaAchivoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.CategoriaArchivo;
import com.pkg.spring.msvc.creditos.services.general.CategoriaArchivoService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/categoria-archivo")
public class CategoriaArchivoController {

    private final CategoriaArchivoService service;

    public CategoriaArchivoController(CategoriaArchivoService service) {
        this.service = service;
    }

    @GetMapping(Constants.App.VERSION + "/all")
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping(Constants.App.VERSION + "/get-id/{id}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("id") Long id){
        return service.getById(id);
    }
    @PostMapping(Constants.App.VERSION + "/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody CategoriaAchivoDto item,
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
    @PutMapping(Constants.App.VERSION + "/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody CategoriaAchivoDto item,
                                                 @PathVariable("id") Long id,
                                                 @RequestAttribute("usuario") JwtUsuario user,
                                                 BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.update(item,id,user);
    }
}
