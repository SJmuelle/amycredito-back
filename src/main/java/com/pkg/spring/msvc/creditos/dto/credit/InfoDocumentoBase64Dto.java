package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "archivoSolicitudId",
        "nombreArchivo",
        "extensionArchivo",
        "base64"
})
@Getter @Setter
@Builder
public class InfoDocumentoBase64Dto {
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("archivoSolicitudId")
    private Long archivoSolicitud;
    @JsonProperty("nombreArchivo")
    private String nombreArchivo;
    @JsonProperty("extensionArchivo")
    private String extensionArchivo;
    @JsonProperty("fechaArchivo")
    private LocalDateTime fechaArchivo;
    @JsonProperty("base64")
    private String base64;
}
