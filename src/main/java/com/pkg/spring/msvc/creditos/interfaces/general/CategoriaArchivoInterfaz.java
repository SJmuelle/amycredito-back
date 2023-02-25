package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.CategoriaAchivoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

public interface CategoriaArchivoInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> save(CategoriaAchivoDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> update(CategoriaAchivoDto item, Long id, JwtUsuario user);
}
