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
        "tasaEfectivaAnual",
        "tasaInteres",
})
public class TasaEfectivaAnualUpdateDto {
    @NotNull
    @JsonProperty("tasaEfectivaAnual")
    private double tasaEfectivaAnual;
    private double tasaInteres;

}
