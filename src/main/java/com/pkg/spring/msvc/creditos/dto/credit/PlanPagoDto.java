package com.pkg.spring.msvc.creditos.dto.credit;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter @Setter
public class PlanPagoDto {
    private int item;
    private Double saldoInicial;
    private Double valorInteres;
    private Double saldoCapital;
    private Double cuotaManejo;
    private Double valorSeguro;
    private Double valorCuota;
    private Double saldoFinal;

}
