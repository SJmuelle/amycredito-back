package com.pkg.spring.msvc.creditos.interfaces.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

public interface FormInterfaz {
    ResponseEntity<RespuestasDto>  stepDatosBasicos (StepDatosBasicoDto step);
    ResponseEntity<RespuestasDto>  stepDatosContato (StepDatosContactoDto step);
    ResponseEntity<RespuestasDto>  stepDatosLaboral (StepDatosLaboralDto step);
    ResponseEntity<RespuestasDto>  stepDatosCredito (StepDatosCreditoDto step);
    ResponseEntity<RespuestasDto>  stepDatosDesembolso (StepDatosDesembolsoDto step);
    ResponseEntity<RespuestasDto>  stepDatosFormaDePago (StepDatosFormaDePagoDto step);
    ResponseEntity<RespuestasDto>  stepDatosReferencia (StepDatosReferenciaDto step, Optional<Long> optionalId);
    ResponseEntity<RespuestasDto> getReferencia(Long numeroCredito);
    ResponseEntity<RespuestasDto> anularReferencia(Long numeroCredito,Long idReferencia);
    ResponseEntity<RespuestasDto> getInfoStepsForm(Long numeroCredito);
    ResponseEntity<RespuestasDto> getAllByCreditos();
    ResponseEntity<RespuestasDto> getAllByCreditosPendienteDeseembolso();
    ResponseEntity<RespuestasDto> simuladorCliente(int plazo, Double monto);


}
