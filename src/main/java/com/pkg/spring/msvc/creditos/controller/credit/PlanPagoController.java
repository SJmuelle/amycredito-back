package com.pkg.spring.msvc.creditos.controller.credit;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.services.credit.PlanPagoService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(path = "/plan-pago")
public class PlanPagoController {

    private PlanPagoService planPagoService;

    public PlanPagoController(PlanPagoService planPagoService) {
        this.planPagoService = planPagoService;
    }

    @PostMapping(Constants.App.VERSION + "/simulador")
    private ResponseEntity<?> simulador(@Valid @RequestBody DatosPlanPagoDto item,
                                        @RequestAttribute("usuario") JwtUsuario user,
                                        BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return planPagoService.simulador(item,user);
    }

    @GetMapping(Constants.App.VERSION + "/get-plan-pago/{tipo}/{id}")
    private ResponseEntity<?> planPago(@Valid @PathVariable("tipo") String tipo, @PathVariable("id") Long id){
        return planPagoService.getPlanPago(tipo,id);
    }

    @GetMapping(Constants.App.VERSION + "/get-cuota-por-pagar/{tipo}/{id}")
    private ResponseEntity<?> getCuotaPorPagar(@Valid @PathVariable("tipo") String tipo,
                                               @PathVariable("id") Long id){
        return planPagoService.getCuotaPorPagar(tipo,id);
    }
    @GetMapping(Constants.App.VERSION + "/get-proceso-cuota-mora")
    private ResponseEntity<?> procesoCuotasEnMora(@RequestAttribute("usuario") JwtUsuario user){

        return planPagoService.procesoCuotasEnMora(user);
    }
    @GetMapping(Constants.App.VERSION + "/get-cuota-pagadas/{tipo}/{id}")
    private ResponseEntity<?> getCuotaPagadas(@Valid @PathVariable("tipo") String tipo,
                                               @PathVariable("id") Long id){
        return planPagoService.getCuotaPagadas(tipo,id);
    }
}
