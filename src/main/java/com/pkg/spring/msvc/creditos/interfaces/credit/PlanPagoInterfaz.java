package com.pkg.spring.msvc.creditos.interfaces.credit;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.credit.PlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

public interface PlanPagoInterfaz {
    public ResponseEntity<RespuestasDto> simulador(DatosPlanPagoDto item, JwtUsuario user);
    public ResponseEntity<RespuestasDto> generador(DatosPlanPagoDto item, JwtUsuario user);
    public ResponseEntity<RespuestasDto> procesoPlanPago(DatosPlanPagoDto item, Boolean guardado, JwtUsuario user);
    public List<PlanPagoDto> generarPlanPago(DatosPlanPagoDto item, JwtUsuario user) throws IOException, ParseException;
    public ResponseEntity<RespuestasDto> getPlanPago(String tipo, Long id);
    public ResponseEntity<RespuestasDto> anularPlanDePago(Long numeroCredito, JwtUsuario user);
    public ResponseEntity<RespuestasDto> getCuotaPorPagar(String tipo, Long id);
    public ResponseEntity<RespuestasDto> getCuotasEnMora(JwtUsuario user);
    public ResponseEntity<RespuestasDto> procesoCuotasEnMora(JwtUsuario user);
    public ResponseEntity<RespuestasDto> getCuotaPagadas(String tipo, Long id);

}
