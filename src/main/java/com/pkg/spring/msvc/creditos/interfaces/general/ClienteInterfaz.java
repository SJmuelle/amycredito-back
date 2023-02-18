package com.pkg.spring.msvc.creditos.interfaces.general;

import com.pkg.spring.msvc.creditos.dto.credit.StepDatosBasicoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import org.springframework.http.ResponseEntity;

public interface ClienteInterfaz {
    ResponseEntity<RespuestasDto> saveCliente(StepDatosBasicoDto datosBasico);
    ResponseEntity<RespuestasDto> getById(String identificacion);
}
