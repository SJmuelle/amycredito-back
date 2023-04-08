package com.pkg.spring.msvc.creditos.controller.security;

import com.pkg.spring.msvc.creditos.dto.general.LineaNegocioDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.security.UsuarioDto;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.services.security.UsuarioService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import com.pkg.spring.msvc.creditos.util.validator.UsuarioValidator;
import jakarta.validation.Valid;
import org.aspectj.apache.bcel.classfile.Constant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("usuario")
public class UsuarioController {

    private final UsuarioService service;
    private final UsuarioValidator validator;
    public UsuarioController(UsuarioService service, UsuarioValidator validator) {
        this.service = service;
        this.validator = validator;
    }

    @GetMapping(Constants.App.VERSION + "/all")
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping(Constants.App.VERSION + "/get-id/{id}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("id") String id){
        return service.getById(id);
    }
    @GetMapping(Constants.App.VERSION + "/get-id-login/{id}")
    private ResponseEntity<RespuestasDto> getIdLogin(@PathVariable("id") String id){
        return service.getByIdInfoLogin(id);
    }

    @PostMapping(path = Constants.App.VERSION+"/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody UsuarioDto dto,
                                               @RequestAttribute("usuario") JwtUsuario user,
                                               BindingResult result){
        RespuestasDto valid = validator.validate(dto,result);
        if (!valid.getValidate()) {
            return ResponseEntity.status(valid.getStatus()).body(valid);
        }
        return service.save((Usuario) valid.getData(),user);
    }

    @PutMapping(Constants.App.VERSION + "/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody UsuarioDto dto,
                                                 @PathVariable("id") String id,
                                                 @RequestAttribute("usuario") JwtUsuario user,
                                                 BindingResult result){
        RespuestasDto valid = validator.validate(dto,result);
        if (!valid.getValidate()) {
            return ResponseEntity.status(valid.getStatus()).body(valid);
        }
        return service.update(dto,id,user);
    }

}
