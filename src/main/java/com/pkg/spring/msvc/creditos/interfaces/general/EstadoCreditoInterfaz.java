package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.EstadoCreditoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

public interface EstadoCreditoInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(String id);
    ResponseEntity<RespuestasDto> save(EstadoCreditoDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> update(EstadoCreditoDto item, String id, JwtUsuario user);
}
