package com.pkg.spring.msvc.creditos.dto.finanza;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroEgreso",
        "numeroSolicitud",
        "documento",
        "fechaEgreso",
        "valorEgreso",
        "detalle"
})
@Getter @Setter
@Builder
public class InfoEgresoDto {
    @JsonProperty("numeroEgreso")
    private Long numeroEgreso;
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("documento")
    private String documento;
    @JsonProperty("fechaEgreso")
    private Date fechaEgreso;
    @JsonProperty("valorEgreso")
    private Double valorEgreso;
    @JsonProperty("detalle")
    private List<InfoDetalleEgresoDto> detalle;
}
