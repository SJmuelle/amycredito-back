package com.pkg.spring.msvc.creditos.dto.finanza;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "numeroPlanPago",
        "valorTotalPago",
        "detalle"
})
@Getter
@Setter
@Builder
public class DatosPagoCuotaDto {
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("numeroPlanPago")
    private Long numeroPlanPago;
    @JsonProperty("valorTotalPago")
    private Double valorTotalPago;
    @JsonProperty("detalle")
    private List<DatosDetallePagosCuotaDto> detalle;
}


