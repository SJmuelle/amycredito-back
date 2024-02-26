package com.pkg.spring.msvc.creditos.interfaces.credit;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import org.springframework.http.ResponseEntity;

public interface WompiInterfaz {
    ResponseEntity<RespuestasDto> getCuotaPorPagar (String documento);
}
