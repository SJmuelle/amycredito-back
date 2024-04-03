package com.pkg.spring.msvc.creditos.interfaces.finanza;

import com.pkg.spring.msvc.creditos.dto.finanza.InterfazIntegracionDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.finanza.CausacionCredito;
import com.pkg.spring.msvc.creditos.entity.finanza.InterfazIntegracion;
import org.springframework.http.ResponseEntity;

public interface IntegracionInterfaz {
    ResponseEntity<RespuestasDto> getAll();
    ResponseEntity<RespuestasDto> save(InterfazIntegracionDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> getInfoIntegracion(String tipoProceso, JwtUsuario user);
    void saveInfoIntegracion(CausacionCredito item, JwtUsuario user);
    InterfazIntegracion getCuenta();
}
