package com.pkg.spring.msvc.creditos.dto.finanza;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroItemPlanPago",
        "valorPago"
})
@Getter
@Setter
@Builder
public class DatosDetallePagosCuotaDto {
    @JsonProperty("numeroItemPlanPago")
    private Long numeroItemPlanPago;
    @JsonProperty("valorPago")
    private Double valorPago;
}
