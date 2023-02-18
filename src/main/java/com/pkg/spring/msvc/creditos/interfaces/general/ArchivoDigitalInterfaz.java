package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.entity.general.EstadoCredito;
import org.springframework.http.ResponseEntity;

public interface ArchivoDigitalInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(Long id);
    ResponseEntity<RespuestasDto> save(ArchivoDigital item);
    ResponseEntity<RespuestasDto> update(ArchivoDigital item, Long id);
}
