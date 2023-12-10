package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "lineaNegocioId",
        "tipoTercero",
        "archivoDigitalId",
        "cartegoriaDigitalId",
        "nombreArchivo",
        "requeridoCliente",
        "requeridoFabrica",
        "archivoDescargable",
        "archivoCargado",
        "archivoSolicitudId"
})
@Getter @Setter
@Builder
public class InfoDocumentosSolicitudDto {

    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("lineaNegocioId")
    private Long lineaNegocio;
    @JsonProperty("tipoTercero")
    private String tipoTercero;
    @JsonProperty("archivoDigitalId")
    private Long archivoDigital;
    @JsonProperty("cartegoriaDigitalId")
    private Long cartegoriaDigital;
    @JsonProperty("nombreArchivo")
    private String nombreArchivo;
    @JsonProperty("requeridoCliente")
    private String requeridoCliente;
    @JsonProperty("requeridoFabrica")
    private String requeridoFabrica;
    @JsonProperty("archivoCargado")
    private String archivoCargado;
    @JsonProperty("archivoDescargable")
    private String archivoDescargable;
    @JsonProperty("archivoSolicitudId")
    private Long archivoSolicitud;
    @JsonProperty("extensionArchivo")
    private String extensionArchivo;
}
