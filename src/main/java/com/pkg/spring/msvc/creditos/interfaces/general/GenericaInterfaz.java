package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Generica;
import org.springframework.http.ResponseEntity;

public interface GenericaInterfaz {
    ResponseEntity<RespuestasDto> getAllCargueInicial(String api, String entidad);
    ResponseEntity<RespuestasDto> create(Generica item);

    String getValorConstante(String entidad, String valor);
}
