package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Generica;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import org.springframework.http.ResponseEntity;

public interface LineaNegocioInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> save(LineaNegocio item);
    ResponseEntity<RespuestasDto> update(LineaNegocio item, Long id);
}
