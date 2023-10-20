package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "tipoTercero",
        "lineaNegocioId",
        "archivoDigitalId",
        "cartegoriaDigitalId",
        "extensionArchivo",
        "base64",
})
@Getter @Setter
@Builder
public class StepDatosDocumentosDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @NotNull(message = "Debe ingresar la linea de negocio")
    @JsonProperty("lineaNegocioId")
    private Long lineaNegocio;

    @NotEmpty(message = "El tipo tercero no pueder estar vacio")
    @NotNull(message = "Debe ingresar el  tipo tercero ")
    @JsonProperty("tipoTercero")
    private String tipoTercero;

    @NotNull(message = "Debe ingresar el numero del archivo digital")
    @JsonProperty("archivoDigitalId")
    private Long archivoDigital;
    @NotNull(message = "Debe ingresar la categoria digital")
    @JsonProperty("cartegoriaDigitalId")
    private Long cartegoriaDigital;
    @NotNull(message = "Debe ingresar la extension del archivo digital")
    @JsonProperty("extensionArchivo")
    private String extensionArchivo;
    @NotNull(message = "Debe ingresar el base64")
    @NotEmpty(message = "Debe ingresar el base64")
    @JsonProperty("base64")
    private String base64;
}
