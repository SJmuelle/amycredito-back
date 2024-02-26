package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.pkg.spring.msvc.creditos.entity.credit.DetallePlanPago;
import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "infoPago",
        "cuotasInfoPago",
        "nombreCompleto",
        "estadoCredito",
        "plazo",
        "valorSolicitado",
        "valorCuota",
        "montoAprobado",
        "tipoDesembolso",
        "tipoCuenta",
        "numeroCuenta",
        "diaDePago",
        "tipoFormula",
        "lineaNegocio"
})
@Getter
@Setter
@Data
@Builder
public class WompiCuotaDto {
    @JsonProperty("infoPago")
    private InfoMoras infoPago;
    @JsonProperty("cuotasInfoPago")
    private List<Long> cuotasInfoPago;
    @JsonProperty("cuotasPlanPago")
    private List<DatosPagoCuotaDto> cuotasPlanPago;
}
