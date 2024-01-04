package com.pkg.spring.msvc.creditos.controller.general;

import com.pkg.spring.msvc.creditos.dto.general.EstadoCreditoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.general.TasaEfectivaAnualDto;
import com.pkg.spring.msvc.creditos.dto.general.TasaEfectivaAnualUpdateDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.services.general.TasaEfectivaAnualService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/tasa-efectiva-anual")
public class TasaEfectivaAnualController {

    private final TasaEfectivaAnualService service;

    public TasaEfectivaAnualController(TasaEfectivaAnualService service) {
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

    @GetMapping(Constants.App.VERSION + "/get-tipo-formula/{tipo}")
    private ResponseEntity<RespuestasDto> getAll(@PathVariable("tipo") String tipo){
        return service.getByTipoFormula(tipo);
    }

    @PostMapping(Constants.App.VERSION + "/save")
    private ResponseEntity<RespuestasDto> save(@Valid @RequestBody TasaEfectivaAnualDto item,
                                               @RequestAttribute("usuario") JwtUsuario user,
                                               BindingResult result
    ){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.save(item,user);
    }
    @PostMapping(Constants.App.VERSION + "/update/{id}")
    private ResponseEntity<RespuestasDto> update(@Valid @RequestBody TasaEfectivaAnualUpdateDto item,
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
