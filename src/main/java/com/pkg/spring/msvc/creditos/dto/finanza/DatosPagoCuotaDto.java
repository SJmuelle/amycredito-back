package com.pkg.spring.msvc.creditos.dto.finanza;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotNull;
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
    @NotNull(message = "Debe ingrasar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @NotNull(message = "Debe ingrasar el numero de plan de pago")
    @JsonProperty("numeroPlanPago")
    private Long numeroPlanPago;
    @NotNull(message = "Debe ingrasar el valor total del pago")
    @JsonProperty("valorTotalPago")
    private Double valorTotalPago;
    @NotNull(message = "Debe ingrasar el detalle")
    @JsonProperty("detalle")
    private List<DatosDetallePagosCuotaDto> detalle;
}


