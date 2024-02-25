package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.BancosDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.system.HelperMail;
import com.pkg.spring.msvc.creditos.services.general.EntidadesBancariasService;
import com.pkg.spring.msvc.creditos.services.utility.EmailService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/entidad-bancaria")
public class EntidadBancariaController {
    private final EntidadesBancariasService service;
    private final EmailService eJemploMail;
    public EntidadBancariaController(EntidadesBancariasService service, EmailService eJemploMail) {
        this.service = service;
        this.eJemploMail = eJemploMail;
    }

    @GetMapping(Constants.App.VERSION + "/all")
    private ResponseEntity<RespuestasDto> getAll(){
        return service.getAll();
    }

    @GetMapping(Constants.App.VERSION + "/get-id/{id}")
    private ResponseEntity<RespuestasDto> getById(@PathVariable("id") Long id){
        return service.getById(id);
    }

    @PostMapping(Constants.App.VERSION + "/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody BancosDto bancosDto,
                                               @RequestAttribute("usuario") JwtUsuario user,
                                               BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.save(bancosDto,user);
    }
    @PutMapping(Constants.App.VERSION + "/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody BancosDto bancosDto,
                                                 @PathVariable("id") Long id,
                                                 @RequestAttribute("usuario") JwtUsuario user,
                                                 BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.update(bancosDto,id,user);
    }


    @GetMapping(Constants.App.VERSION + "/get-ids/{id}")
    private ResponseEntity<?> getByIsd(@PathVariable("id") Long id){
        eJemploMail.envioCorreo(HelperMail.builder().to("lcantillo2@hotmail.com").text("hola este es una prueba").build());
        return null;
    }


}
