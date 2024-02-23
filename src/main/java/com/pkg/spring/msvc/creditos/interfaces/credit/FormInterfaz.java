package com.pkg.spring.msvc.creditos.interfaces.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

public interface FormInterfaz {
    ResponseEntity<RespuestasDto>  stepDatosBasicos (StepDatosBasicoDto step, JwtUsuario user);
    ResponseEntity<RespuestasDto>  stepDatosContato (StepDatosContactoDto step, JwtUsuario user);
    ResponseEntity<RespuestasDto>  stepDatosLaboral (StepDatosLaboralDto step, JwtUsuario user);
    ResponseEntity<RespuestasDto>  stepDatosCredito (StepDatosCreditoDto step, JwtUsuario user);
    ResponseEntity<RespuestasDto>  stepDatosDesembolso (StepDatosDesembolsoDto step, JwtUsuario user);
    ResponseEntity<RespuestasDto>  stepDatosFormaDePago (StepDatosFormaDePagoDto step, JwtUsuario user);
    ResponseEntity<RespuestasDto>  stepDatosReferencia (StepDatosReferenciaDto step, Optional<Long> optionalId, JwtUsuario user);
    ResponseEntity<RespuestasDto> getReferencia(Long numeroCredito);
    ResponseEntity<RespuestasDto> getReferenciaTipo(Long numeroCredito, String tipo);
    ResponseEntity<RespuestasDto> anularReferencia(Long numeroCredito,Long idReferencia, JwtUsuario user);
    ResponseEntity<RespuestasDto> eliminarReferencia(Long numeroCredito,Long idReferencia, JwtUsuario user);
    ResponseEntity<RespuestasDto> getInfoStepsForm(Long numeroCredito);
    ResponseEntity<RespuestasDto> getAllByCreditos();
    ResponseEntity<RespuestasDto> getAllByCreditosCliente(String identificacion);
    ResponseEntity<RespuestasDto> getAllByCreditosPendienteDeseembolso();
    ResponseEntity<RespuestasDto> terminarProcesoForm(Long numeroCredito, JwtUsuario user);
    ResponseEntity<RespuestasDto> desembolso(InfoCreditos creditos, JwtUsuario user);
    ResponseEntity<RespuestasDto> getAllCreditosExcel();
    ResponseEntity<RespuestasDto> abonoExcel(DatosAbonoExcel creditos, JwtUsuario user);
    ResponseEntity<RespuestasDto> getHistoricoAbonosByCredito(Long numeroCredito, JwtUsuario user);
    ResponseEntity<RespuestasDto> cambioEstadoCredito(CambioEstadoCreditoDto request, JwtUsuario user);
    ResponseEntity<RespuestasDto> stepDatosCodeudor(StepDatosCodeudorDto request, JwtUsuario user);
    ResponseEntity<RespuestasDto> flujoSgtStep(Long linea, Long stepActual, JwtUsuario user);
    ResponseEntity<RespuestasDto> flujoSteps(Long linea, JwtUsuario user);
    ResponseEntity<RespuestasDto> cardsEstado(Long linea, JwtUsuario user);
    ResponseEntity<RespuestasDto> creditoGo(DatosCreditoGoDto creditoGoDto, JwtUsuario user);

}
