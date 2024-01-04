package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.LineaNegocioDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.general.TasaEfectivaAnualDto;
import com.pkg.spring.msvc.creditos.dto.general.TasaEfectivaAnualUpdateDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

public interface TasaEfectivaAnualInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> getByTipoFormula(String tipo);
    ResponseEntity<RespuestasDto> save(TasaEfectivaAnualDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> update(TasaEfectivaAnualUpdateDto item, Long id, JwtUsuario user);
}
