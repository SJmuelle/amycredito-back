package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.ArchivoDigitalDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.entity.general.EstadoCredito;
import org.springframework.http.ResponseEntity;

public interface ArchivoDigitalInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> save(ArchivoDigitalDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> update(ArchivoDigitalDto item, Long id, JwtUsuario user);
}
