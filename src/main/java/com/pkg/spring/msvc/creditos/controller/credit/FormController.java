package com.pkg.spring.msvc.creditos.controller.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.services.credit.FormService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@CrossOrigin("*")
@RestController
@RequestMapping(value = "/form")
public class FormController {

    private final FormService service;

    public FormController(FormService service) {
        this.service = service;
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-basicos", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosBasico(@Valid @RequestBody StepDatosBasicoDto datosBasico,
                                                      @RequestAttribute("usuario") JwtUsuario user,
                                                      BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosBasicos(datosBasico, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-contacto", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosContato(@Valid @RequestBody StepDatosContactoDto datosContacto,
                                                       @RequestAttribute("usuario") JwtUsuario user,
                                                       BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosContato(datosContacto, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-laboral", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosLaboral(@Valid @RequestBody StepDatosLaboralDto datosLaboral,
                                                       @RequestAttribute("usuario") JwtUsuario user,
                                                       BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosLaboral(datosLaboral, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-credito", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosCredito(@Valid @RequestBody StepDatosCreditoDto datosCredito,
                                                       @RequestAttribute("usuario") JwtUsuario user,
                                                       BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosCredito(datosCredito, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-desembolso", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosDesembolso(@Valid @RequestBody StepDatosDesembolsoDto datosDesembolso,
                                                          @RequestAttribute("usuario") JwtUsuario user,
                                                          BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosDesembolso(datosDesembolso, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-forma-pago", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosFormaPago(@Valid @RequestBody StepDatosFormaDePagoDto datosFormaDePago,
                                                         @RequestAttribute("usuario") JwtUsuario user,
                                                         BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosFormaDePago(datosFormaDePago, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-referencia", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosReferencia(@Valid @RequestBody StepDatosReferenciaDto datosReferencia,
                                                          @PathVariable Optional<Long> optionalId,
                                                          @RequestAttribute("usuario") JwtUsuario user,
                                                          BindingResult result) {

        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosReferencia(datosReferencia, optionalId, user);
    }

    @PutMapping(value = Constants.App.VERSION + "/datos-referencia/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> updateReferencia(@Valid @RequestBody StepDatosReferenciaDto datosReferencia,
                                                           @PathVariable("id") Optional<Long> optionalId,
                                                           @RequestAttribute("usuario") JwtUsuario user,
                                                           BindingResult result) {

        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosReferencia(datosReferencia, optionalId, user);
    }

    @GetMapping(Constants.App.VERSION + "/get-referencia/{id}")
    private ResponseEntity<RespuestasDto> getReferencia(@Valid @PathVariable("id") Long numeroCredito) {
        return service.getReferencia(numeroCredito);
    }

    @GetMapping(Constants.App.VERSION + "/get-referencia-tipo/{tipo}/{id}")
    private ResponseEntity<RespuestasDto> getReferenciaTipo(@Valid @PathVariable("tipo") String tipo, @PathVariable("id") Long numeroCredito) {
        return service.getReferenciaTipo(numeroCredito, tipo);
    }

    @GetMapping(Constants.App.VERSION + "/aunlar-referencia/{id}/{refe}")
    private ResponseEntity<RespuestasDto> aunlarReferencia(@Valid @PathVariable("id") Long numeroCredito,
                                                           @PathVariable("refe") Long idReferencia,
                                                           @RequestAttribute("usuario") JwtUsuario user) {
        return service.anularReferencia(numeroCredito, idReferencia, user);
    }

    @GetMapping(Constants.App.VERSION + "/eliminar-referencia/{id}/{refe}")
    private ResponseEntity<RespuestasDto> eliminarReferencia(@Valid @PathVariable("id") Long numeroCredito,
                                                             @PathVariable("refe") Long idReferencia,
                                                             @RequestAttribute("usuario") JwtUsuario user) {
        return service.eliminarReferencia(numeroCredito, idReferencia, user);
    }

    @GetMapping(Constants.App.VERSION + "/get-steps-info/{id}")
    private ResponseEntity<RespuestasDto> getStepsInfo(@Valid @PathVariable("id") Long numeroCredito) {
        return service.getInfoStepsForm(numeroCredito);
    }

    @GetMapping(Constants.App.VERSION + "/get-all-creditos")
    private ResponseEntity<RespuestasDto> getAllByCreditos() {
        return service.getAllByCreditos();
    }

    @GetMapping(Constants.App.VERSION + "/get-all-creditos-cliente/{cedula}")
    private ResponseEntity<RespuestasDto> getAllByCreditosCliente(@Valid @PathVariable("cedula") String cedula) {
        return service.getAllByCreditosCliente(cedula);
    }

    @GetMapping(Constants.App.VERSION + "/get-all-pendiente-desembolso")
    private ResponseEntity<RespuestasDto> getAllByCreditosPendienteDesembolso() {
        return service.getAllByCreditosPendienteDeseembolso();
    }

    @GetMapping(Constants.App.VERSION + "/terminar-proceso-form/{id}")
    private ResponseEntity<RespuestasDto> terminarProcesoForm(@Valid @PathVariable("id") Long numeroCredito,
                                                              @RequestAttribute("usuario") JwtUsuario user) {
        return service.terminarProcesoForm(numeroCredito, user);
    }

    @PostMapping(Constants.App.VERSION + "/desembolso")
    private ResponseEntity<RespuestasDto> desembolso(@Valid @RequestBody InfoCreditos creditos,
                                                     @RequestAttribute("usuario") JwtUsuario user) {
        return service.desembolso(creditos, user);
    }

    @GetMapping(Constants.App.VERSION + "/creditos-excel-all")
    private ResponseEntity<RespuestasDto> obtenerInfCreditosExcel(@RequestAttribute("usuario") JwtUsuario user) {
        return service.getAllCreditosExcel();
    }

    @PostMapping(Constants.App.VERSION + "/abono-credito-excel")
    private ResponseEntity<RespuestasDto> abonoExcel(@Valid @RequestBody DatosAbonoExcel creditos,
                                                     @RequestAttribute("usuario") JwtUsuario user) {
        return service.abonoExcel(creditos, user);
    }

    @GetMapping(Constants.App.VERSION + "/historico-abono-excel-all/{id}")
    private ResponseEntity<RespuestasDto> obtenerInfHistoricoCreditosExcel(@Valid @PathVariable("id") Long numeroCredito,
                                                                           @RequestAttribute("usuario") JwtUsuario user) {
        return service.getHistoricoAbonosByCredito(numeroCredito, user);
    }

    @PostMapping(Constants.App.VERSION + "/cambio-estado-credito")
    private ResponseEntity<RespuestasDto> cambioExcel(@Valid @RequestBody CambioEstadoCreditoDto request,
                                                      @RequestAttribute("usuario") JwtUsuario user) {
        return service.cambioEstadoCredito(request, user);
    }

    @PostMapping(value = Constants.App.VERSION + "/datos-codeudor", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosCodeudor(@Valid @RequestBody StepDatosCodeudorDto datosCodeudor,
                                                        @RequestAttribute("usuario") JwtUsuario user,
                                                        BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.stepDatosCodeudor(datosCodeudor, user);
    }

    @GetMapping(Constants.App.VERSION + "/flujo-step-x-linea/{linea}/{stepActual}")
    private ResponseEntity<RespuestasDto> obtenerFlujoSgtStep(@Valid
                                                           @PathVariable("linea") Long linea,
                                                           @PathVariable("stepActual") Long stepActual,
                                                           @RequestAttribute("usuario") JwtUsuario user) {
        return service.flujoSgtStep(linea, stepActual, user);
    }

    @GetMapping(Constants.App.VERSION + "/flujo-steps/{linea}")
    private ResponseEntity<RespuestasDto> obtenerFlujoStep(@Valid
                                                           @PathVariable("linea") Long linea,
                                                           @RequestAttribute("usuario") JwtUsuario user) {
        return service.flujoSteps(linea, user);
    }
    @GetMapping(Constants.App.VERSION + "/cards-estados")
    private ResponseEntity<RespuestasDto> cardsEstados(/*@Valid
                                                           @PathVariable("linea") Long linea,*/
                                                           @RequestAttribute("usuario") JwtUsuario user) {
        return service.cardsEstado(1L, user);
    }




    @PostMapping(value = Constants.App.VERSION + "/datos-credito-go", consumes = {MediaType.APPLICATION_JSON_VALUE},
            produces = {MediaType.APPLICATION_JSON_VALUE})
    private ResponseEntity<RespuestasDto> datosCreditoGo(@Valid @RequestBody DatosCreditoGoDto creditoGoDto,
                                                         @RequestAttribute("usuario") JwtUsuario user,
                                                         BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.creditoGo(creditoGoDto, user);
    }

}
