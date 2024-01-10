package com.pkg.spring.msvc.creditos.mapper.credit;

import com.pkg.spring.msvc.creditos.dto.credit.IInfoBasicoCliente;
import com.pkg.spring.msvc.creditos.dto.credit.InfoBasicoCliente;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2024-01-09T19:18:01-0500",
    comments = "version: 1.5.3.Final, compiler: javac, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class DatoReporteMapperImpl implements DatoReporteMapper {

    @Override
    public InfoBasicoCliente mapToDto(IInfoBasicoCliente entity) {
        if ( entity == null ) {
            return null;
        }

        InfoBasicoCliente.InfoBasicoClienteBuilder infoBasicoCliente = InfoBasicoCliente.builder();

        infoBasicoCliente.numeroPagare( entity.getNumeroPagare() );
        infoBasicoCliente.ciudadFecha( entity.getCiudadFecha() );
        infoBasicoCliente.nombreTitular( entity.getNombreTitular() );
        infoBasicoCliente.identificacionTitular( entity.getIdentificacionTitular() );
        infoBasicoCliente.tipoIdentificacionTitular( entity.getTipoIdentificacionTitular() );
        infoBasicoCliente.expedicionTitular( entity.getExpedicionTitular() );
        infoBasicoCliente.direccionTitular( entity.getDireccionTitular() );
        infoBasicoCliente.celularTitular( entity.getCelularTitular() );
        infoBasicoCliente.calidadFirmaTitular( entity.getCalidadFirmaTitular() );
        infoBasicoCliente.representanteApoderadoTitular( entity.getRepresentanteApoderadoTitular() );
        infoBasicoCliente.nombreCodeudor( entity.getNombreCodeudor() );
        infoBasicoCliente.identificacionCodeudor( entity.getIdentificacionCodeudor() );
        infoBasicoCliente.tipoIdentificacionCodeudor( entity.getTipoIdentificacionCodeudor() );
        infoBasicoCliente.expedicionCodeudor( entity.getExpedicionCodeudor() );
        infoBasicoCliente.calidadFirmaCodeudor( entity.getCalidadFirmaCodeudor() );
        infoBasicoCliente.representanteApoderadoCodeudor( entity.getRepresentanteApoderadoCodeudor() );
        infoBasicoCliente.x( entity.getX() );
        infoBasicoCliente.ciudadFirma( entity.getCiudadFirma() );
        infoBasicoCliente.annoFirma( entity.getAnnoFirma() );
        infoBasicoCliente.mesFirma( entity.getMesFirma() );
        infoBasicoCliente.diasFirma( entity.getDiasFirma() );

        return infoBasicoCliente.build();
    }
}
