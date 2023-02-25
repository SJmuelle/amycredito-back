package com.pkg.spring.msvc.creditos.interfaces.security;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import org.springframework.http.ResponseEntity;

public interface UsuarioInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(String identificacion);
    ResponseEntity<RespuestasDto> save(Usuario usuario, JwtUsuario user);
    ResponseEntity<RespuestasDto> update(Usuario usuario, String identificacion, JwtUsuario user);
}
