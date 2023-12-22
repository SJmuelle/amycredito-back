package com.pkg.spring.msvc.creditos.dto.general;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.pkg.spring.msvc.creditos.entity.general.TipoFormula;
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
        "periodo",
        "anno",
        "mes",
        "tipoFormula",
        "tasaInteres",
        "tasaPorcentaje"
})
public class TasaEfectivaAnualDto {
    @NotNull
    @NotEmpty
    @JsonProperty("periodo")
    private String periodo;
    @NotNull
    @JsonProperty("anno")
    private int anno;
    @NotNull
    @JsonProperty("mes")
    private int mes;
    @NotNull
    @JsonProperty("tipoFormula")
    private String tipoFormula;
    @NotNull
    @JsonProperty("tasaInteres")
    private int tasaInteres;
    @NotNull
    @JsonProperty("tasaPorcentaje")
    private double tasaPorcentaje;

}
