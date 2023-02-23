package com.pkg.spring.msvc.creditos.dto.finanza;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroItem",
        "documentoReferencia",
        "valorDetalle"
})
@Getter
@Setter
@Builder
public class InfoDetalleEgresoDto {
    @JsonProperty("numeroItem")
    private int numeroItem;
    @JsonProperty("documentoReferencia")
    private String documentoReferencia;
    @JsonProperty("valorDetalle")
    private Double valorDetalle;
}
