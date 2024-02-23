package com.pkg.spring.msvc.creditos.dto.credit;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter
public class PlanPagoDto {
    private int item;
    private Long numeroCredito;
    private Long idSimulacion;
    private String fechaDePago;
    private Double saldoInicial;
    private Double valorInteres;
    private Double saldoCapital;
    private Double cuotaManejo;
    private Double valorSeguro;
    private Double valorCuota;
    private Double saldoFinal;

}
