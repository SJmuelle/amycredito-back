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
    @JsonProperty("nombreCompleto")
    private String nombreCompleto;
    @JsonProperty("cuotaMes")
    private double cuotaMes;
    @JsonProperty("diasMora")
    private Integer diasMora;
    @JsonProperty("totalCredito")
    private double totalCredito;
    @JsonProperty("cantCuotasTotales")
    private Integer cantCuotasTotales;
    @JsonProperty("cantCuotasPagadas")
    private Integer cantCuotasPagadas;
}
