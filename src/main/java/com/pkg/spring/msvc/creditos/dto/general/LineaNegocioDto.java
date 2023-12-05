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
        "id",
        "nombre",
        "tipoFormula"
})
public class LineaNegocioDto {
    @JsonProperty("id")
    private Long id;
    @NotNull
    @NotEmpty
    @JsonProperty("nombre")
    private String nombre;
    @NotNull
    @NotEmpty
    @JsonProperty("tipoFormula")
    private String tipoFormula;
}
