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
        "plazo",
        "valorSolicitado",
        "cuotaMensual"
})
@Getter @Setter
@Builder
public class StepDatosCreditoDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;

    @NotNull(message = "Debe ingresar el plazo")
    @JsonProperty("plazo")
    private Integer plazo;

    @NotNull(message = "Debe ingresar el monto a solicitar")
    @JsonProperty("monto")
    private Integer monto;

    @NotNull(message = "Debe ingresar la cuota mensual")
    @JsonProperty("cuotaMensual")
    private Integer cuotaMensual;

}
