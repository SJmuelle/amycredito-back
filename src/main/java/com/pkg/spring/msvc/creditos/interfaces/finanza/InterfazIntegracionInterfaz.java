package com.pkg.spring.msvc.creditos.interfaces.finanza;

import com.pkg.spring.msvc.creditos.dto.finanza.InterfazIntegracionDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

public interface InterfazIntegracionInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> save(InterfazIntegracionDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> getInfoIntegracion(String tipoProceso, JwtUsuario user);
}
