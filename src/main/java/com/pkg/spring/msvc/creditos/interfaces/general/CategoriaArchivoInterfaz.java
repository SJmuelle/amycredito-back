package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.CategoriaArchivo;
import com.pkg.spring.msvc.creditos.entity.general.EstadoCredito;
import org.springframework.http.ResponseEntity;

public interface CategoriaArchivoInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> save(CategoriaArchivo item);
    ResponseEntity<RespuestasDto> update(CategoriaArchivo item, Long id);
}
