package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import org.springframework.http.ResponseEntity;

public interface TipoFormulaInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(String id);
}
