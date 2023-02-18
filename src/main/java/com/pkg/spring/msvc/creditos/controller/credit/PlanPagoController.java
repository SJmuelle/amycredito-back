package com.pkg.spring.msvc.creditos.controller.credit;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.repository.general.LineaNegocioRepository;
import com.pkg.spring.msvc.creditos.services.credit.PlanPagoService;
import com.pkg.spring.msvc.creditos.util.Common;
import com.pkg.spring.msvc.creditos.util.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class PlanPagoController {

    private PlanPagoService planPagoService;

    public PlanPagoController(PlanPagoService planPagoService) {
        this.planPagoService = planPagoService;
    }

    @PostMapping(Constants.App.VERSION + "/simulador")
    private ResponseEntity<?> simulador(@Valid @RequestBody DatosPlanPagoDto item, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return planPagoService.simulador(item);
    }

}
