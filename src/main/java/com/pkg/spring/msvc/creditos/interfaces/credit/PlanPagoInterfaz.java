package com.pkg.spring.msvc.creditos.interfaces.credit;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.credit.PlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import org.springframework.http.ResponseEntity;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

public interface PlanPagoInterfaz {
    public ResponseEntity<RespuestasDto> simulador(DatosPlanPagoDto item);
    public ResponseEntity<RespuestasDto> generador(DatosPlanPagoDto item);
    public ResponseEntity<RespuestasDto> procesoPlanPago(DatosPlanPagoDto item, Boolean guardado);
    public List<PlanPagoDto> generarPlanPago(DatosPlanPagoDto item) throws IOException, ParseException;
    public ResponseEntity<RespuestasDto> getPlanPago(String tipo, Long id);

}
