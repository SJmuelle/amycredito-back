package com.pkg.spring.msvc.creditos.dto.credit;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ICreditExcelImpl implements  ICreditExcel{
    private Long numeroCredito;
    private String nombreCompleto;
    private String telefono;
    private String fecha;
    private int tiempoProyectado;
    private int tiempoTranscurido;
    private Double valorCredito;
    private Double tasaInteres;
    private Double valorInteres;
    private Double valorCuota;
    private Double valorAbono;
    private Double valorTotal;
    private Double valorSaldo;
    private String observacion;
}
