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
        "estadoCredito",
        "motivoRechazo"
})
@Getter
@Setter
@Builder
public class CambioEstadoCreditoDto {
    @NotNull(message = "El numero credito no puede estar nulo")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @NotNull(message = "El estado credito no puede estar vacio")
    @JsonProperty("estadoCredito")
    private String estadoCredito;
    private String motivoRechazo;
}
