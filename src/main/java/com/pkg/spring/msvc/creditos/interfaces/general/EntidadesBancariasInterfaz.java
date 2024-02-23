package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.ArchivoDigitalDto;
import com.pkg.spring.msvc.creditos.dto.general.BancosDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

public interface EntidadesBancariasInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> save(BancosDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> update(BancosDto item, Long id, JwtUsuario user);

}
