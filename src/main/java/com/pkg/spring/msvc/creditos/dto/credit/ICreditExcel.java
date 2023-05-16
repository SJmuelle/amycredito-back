package com.pkg.spring.msvc.creditos.dto.credit;
public interface ICreditExcel {

    Long getNumeroCredito();
    String getNombreCompleto();
    String getTelefono();
    String getFecha();
    int getTiempoProyectado();
    int getTiempoTranscurido();
    Double getValorCredito();
    Double getTasaInteres();
    Double getValorInteres();
    Double getValorCuota();
    Double getValorAbono();
    Double getValorTotal();
    Double getValorSaldo();
    String getObservacion();
}
