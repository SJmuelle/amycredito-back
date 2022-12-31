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
        "tipoCuota",
        "tarjetaEmbargada",
        "claveTarjeta"
})
@Getter @Setter
@Builder
public class StepDatosFormaDePagoDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;

    @NotEmpty(message = "El tipo de cuota no pueder estar vacio")
    @NotNull(message = "Debe ingresar el tipo de cuota")
    @JsonProperty("tipoCuota")
    private String tipoCuota;

    @NotEmpty(message = "El campo tarjeta embargada no pueder estar vacio")
    @NotNull(message = "Debe ingresar el campo tarjeta embargada")
    @JsonProperty("tarjetaEmbargada")
    private String tarjetaEmbargada;

    @NotEmpty(message = "La clave de la tarjeta no pueder estar vacio")
    @NotNull(message = "Debe ingresar la clave de la tarjeta")
    @JsonProperty("claveTarjeta")
    private String claveTarjeta;
}






