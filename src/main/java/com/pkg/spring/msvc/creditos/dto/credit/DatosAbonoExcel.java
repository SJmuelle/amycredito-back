package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "valorAbono",
        "observacion",
})
@Getter
@Setter
@Builder
public class DatosAbonoExcel {
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("valorAbono")
    private Double valorAbono;
    @NotEmpty(message = "No debe estar vacio")
    @JsonProperty("observacion")
    private String observacion;
}
