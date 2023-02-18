package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "lineaNegocioId",
        "archivoDigitalId",
        "archivoSolicitudId"
})
@Getter
@Setter
@Builder
public class AnularDocumentoDto {
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("lineaNegocioId")
    private Long lineaNegocio;
    @JsonProperty("archivoDigitalId")
    private Long archivoDigital;
    @JsonProperty("archivoSolicitudId")
    private Long archivoSolicitud;
}
