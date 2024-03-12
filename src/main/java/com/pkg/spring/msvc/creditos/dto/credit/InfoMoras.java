package com.pkg.spring.msvc.creditos.dto.credit;

public interface InfoMoras {
    Long getNroCredito();
    String getDocumento();
    String getNombreCompleto();
    String getCorreoElectronico();
    Double getValorMora();
    Integer getDiasMora();
    Double getTotalCredito();
    Integer getCantCuotasPagadas();
    Integer getCantCuotasTotales();

}
