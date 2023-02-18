package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.EstadoCredito;
import com.pkg.spring.msvc.creditos.entity.general.Generica;
import org.springframework.http.ResponseEntity;

public interface EstadoCreditoInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> getById(String id);
    ResponseEntity<RespuestasDto> save(EstadoCredito item);
    ResponseEntity<RespuestasDto> update(EstadoCredito item, String id);
}
