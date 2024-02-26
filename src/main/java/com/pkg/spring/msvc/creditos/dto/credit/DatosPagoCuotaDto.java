package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "lineaNegocio",
        "numeroSolicitud",
        "planPagoId",
        "detallePlanPagoId",
        "FechaPago",
        "itemPlanPago",
        "valorSaldoCuota",
        "valorAbonoCuota",
        "valorCuota",
        "estadoCuota",
        "diasMora",
})
@Getter @Setter
@Builder
public class DatosPagoCuotaDto {
    @JsonProperty("lineaNegocio")
    public Long lineaNegocio;
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("planPagoId")
    private Long planPagoId;
    @JsonProperty("detallePlanPagoId")
    private Long detallePlanPagoId;
    @JsonProperty("FechaPago")
    private Date FechaPago;
    @JsonProperty("itemPlanPago")
    private int itemPlanPago;
    @JsonProperty("valorSaldoCuota")
    private Double valorSaldoCuota;
    @JsonProperty("valorAbonoCuota")
    private Double valorAbonoCuota;
    @JsonProperty("valorCuota")
    private Double valorCuota;
    @JsonProperty("estadoCuota")
    private String estadoCuota;
    @JsonProperty("diasMora")
    private Integer diasMora;

    @JsonProperty("infoPago")
    private Boolean infoPago;

    @JsonProperty("infoCliente")
    private IInfoBasicoCliente infoCliente;
}
