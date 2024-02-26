package com.pkg.spring.msvc.creditos.controller.credit;

import com.pkg.spring.msvc.creditos.interfaces.credit.WompiInterfaz;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(path = "/wompi")
@RequiredArgsConstructor
public class WompiController {

    private final WompiInterfaz wompiInterfaz;

    @GetMapping(Constants.App.VERSION + "/get-valor-a-apagar/{documento}")
    private ResponseEntity<?> planPago(@Valid @PathVariable("documento") String documento){
        return wompiInterfaz.getCuotaPorPagar(documento);
    }

}
