package com.pkg.spring.msvc.creditos.controller.finanza;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.credit.StepDatosDocumentosDto;
import com.pkg.spring.msvc.creditos.dto.finanza.DatosPagoCuotaDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.services.finanza.PagosCuotasService;
import com.pkg.spring.msvc.creditos.util.Common;
import com.pkg.spring.msvc.creditos.util.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(path = "/pagos")
public class PagoCuotaController {

    private final PagosCuotasService service;

    public PagoCuotaController(PagosCuotasService service) {
        this.service = service;
    }

    @PostMapping(Constants.App.VERSION + "/cuota-credito")
    private ResponseEntity<RespuestasDto> pagarC(@Valid @RequestBody DatosPagoCuotaDto item, BindingResult result){
        if (result.hasErrors()){
            var validate = Common.jsonToValidate(result);
            if(!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.generarPago(item);
    }
}
