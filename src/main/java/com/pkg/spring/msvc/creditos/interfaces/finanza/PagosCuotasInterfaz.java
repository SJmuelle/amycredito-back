package com.pkg.spring.msvc.creditos.interfaces.finanza;

import com.pkg.spring.msvc.creditos.dto.credit.AnularDocumentoDto;
import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.finanza.DatosPagoCuotaDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

public interface PagosCuotasInterfaz {
    ResponseEntity<RespuestasDto> generarPago(DatosPagoCuotaDto item, JwtUsuario user);
   // ResponseEntity<RespuestasDto> anularPago(DatosPlanPagoDto item);
}
