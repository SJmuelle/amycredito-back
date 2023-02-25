package com.pkg.spring.msvc.creditos.dto.general;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "estadoCredito",
        "nombreEstadoCredito"
})
public class EstadoCreditoDto {
    @NotNull(message = "Debe ingresar la propiedad estado credito")
    @NotEmpty(message = "El estado de credito no debe estar vacio")
    @JsonProperty("estadoCredito")
    private String estadoCredito;
    @NotNull(message = "Debe ingresar la propiedad estado credito")
    @NotEmpty(message = "El nombre de estado de credito no debe estar vacio")
    @JsonProperty("nombreEstadoCredito")
    private String nombreEstadoCredito;
}
