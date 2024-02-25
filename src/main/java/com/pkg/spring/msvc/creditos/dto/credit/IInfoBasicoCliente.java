package com.pkg.spring.msvc.creditos.dto.credit;

public interface IInfoBasicoCliente {
    //Datos encabezado
    Long getNumeroPagare();
    String getCiudadFecha();
    Long getLineaNegocio();
    Long getNumeroCredito();

    //Datos titular
    String getNombreTitular();
    String getIdentificacionTitular();
    String getTipoIdentificacionTitular();
    String getExpedicionTitular();
    String getDireccionTitular();
    String getCelularTitular();
    String getCalidadFirmaTitular();
    String getRepresentanteApoderadoTitular();


    //Datos codeudor
    String getNombreCodeudor();
    String getIdentificacionCodeudor();
    String getTipoIdentificacionCodeudor();
    String getExpedicionCodeudor();
    String getCalidadFirmaCodeudor();
    String getRepresentanteApoderadoCodeudor();


    //datos generales
    String getX();
    String getCiudadFirma();
    String getAnnoFirma();
    String getMesFirma();
    String getDiasFirma();

    String getCorreoElectronico();
}
