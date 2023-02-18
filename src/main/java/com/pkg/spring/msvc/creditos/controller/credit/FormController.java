package com.pkg.spring.msvc.creditos.controller.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.credit.FormService;
import com.pkg.spring.msvc.creditos.util.Common;
import com.pkg.spring.msvc.creditos.util.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
@CrossOrigin("*")
@RestController
@RequestMapping(path = "/form")
public class FormController {

    private final FormService service;

    public FormController(FormService service) {
        this.service = service;
    }

    @PostMapping(Constants.App.VERSION + "/datos-basicos")
    private ResponseEntity<RespuestasDto> datosBasico(@Valid @RequestBody StepDatosBasicoDto datosBasico, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosBasicos(datosBasico);
    }

    @PostMapping(Constants.App.VERSION +  "/datos-contacto")
    private ResponseEntity<RespuestasDto> datosContato(@Valid @RequestBody StepDatosContactoDto datosContacto, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosContato(datosContacto);
    }

    @PostMapping(Constants.App.VERSION + "/datos-laboral")
    private ResponseEntity<RespuestasDto> datosLaboral(@Valid @RequestBody StepDatosLaboralDto datosLaboral, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosLaboral(datosLaboral);
    }

    @PostMapping(Constants.App.VERSION + "/datos-credito")
    private ResponseEntity<RespuestasDto> datosCredito(@Valid @RequestBody StepDatosCreditoDto datosCredito, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosCredito(datosCredito);
    }

    @PostMapping(Constants.App.VERSION + "/datos-desembolso")
    private ResponseEntity<RespuestasDto> datosDesembolso(@Valid @RequestBody StepDatosDesembolsoDto datosDesembolso, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosDesembolso(datosDesembolso);
    }

    @PostMapping(Constants.App.VERSION + "/datos-forma-pago")
    private ResponseEntity<RespuestasDto> datosFormaPago(@Valid @RequestBody StepDatosFormaDePagoDto datosFormaDePago, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosFormaDePago(datosFormaDePago);
    }

    @PostMapping(Constants.App.VERSION + "/datos-referencia")
    private ResponseEntity<RespuestasDto> datosReferencia(@Valid @RequestBody StepDatosReferenciaDto datosReferencia, @PathVariable Optional<Long> optionalId, BindingResult result){

        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosReferencia(datosReferencia, optionalId);
    }

    @PutMapping(Constants.App.VERSION + "/datos-referencia/{id}")
    private ResponseEntity<RespuestasDto> updateReferencia(@Valid @RequestBody StepDatosReferenciaDto datosReferencia, @PathVariable("id") Optional<Long> optionalId, BindingResult result){

        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosReferencia(datosReferencia, optionalId);
    }

    @GetMapping(Constants.App.VERSION + "/get-referencia/{id}")
    private ResponseEntity<RespuestasDto> getReferencia(@Valid @PathVariable("id") Long numeroCredito){
        return service.getReferencia(numeroCredito);
    }

    @GetMapping(Constants.App.VERSION + "/aunlar-referencia/{id}/{refe}")
    private ResponseEntity<RespuestasDto> getReferencia(@Valid @PathVariable("id") Long numeroCredito, @PathVariable("refe") Long idReferencia){
        return service.anularReferencia(numeroCredito,idReferencia);
    }

    @GetMapping(Constants.App.VERSION + "/get-steps-info/{id}")
    private ResponseEntity<RespuestasDto> getStepsInfo(@Valid @PathVariable("id") Long numeroCredito){
        return service.getInfoStepsForm(numeroCredito);
    }

    @GetMapping(Constants.App.VERSION + "/get-all-creditos")
    private ResponseEntity<RespuestasDto> getAllByCreditos(){
        return service.getAllByCreditos();
    }

    @GetMapping(Constants.App.VERSION + "/get-all-pendiente-desembolso")
    private ResponseEntity<RespuestasDto> getAllByCreditosPendienteDesembolso(){
        return service.getAllByCreditosPendienteDeseembolso();
    }

    @PostMapping(Constants.App.VERSION + "/simulacion")
    private ResponseEntity<RespuestasDto> planPago(@Valid @RequestBody StepDatosReferenciaDto datosReferencia, @PathVariable Optional<Long> optionalId, BindingResult result){

        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosReferencia(datosReferencia, optionalId);
    }
}
