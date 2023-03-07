package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import org.springframework.http.ResponseEntity;

public interface BarrioInterfaz {
    ResponseEntity<RespuestasDto> getAllByCiudad(String ciudad);
}
