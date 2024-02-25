package com.pkg.spring.msvc.creditos.dto.credit;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.pkg.spring.msvc.creditos.dto.general.LineaNegocioDto;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "identificacion",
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
@Getter @Setter
@Data
@Builder
public class InfoCreditos {

    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("identificacion")
    private String identificacion;
    @JsonProperty("nombreCompleto")
    private String nombreCompleto;
    @JsonProperty("estadoCredito")
    private String estadoCredito;
    @JsonProperty("nombreEstadoCredito")
    private String nombreEstadoCredito;
    @JsonProperty("plazo")
    private Integer plazo;
    @JsonProperty("valorSolicitado")
    private Double valorSolicitado;
    @JsonProperty("valorCuota")
    private Double valorCuota;
    @JsonProperty("montoAprobado")
    private Double montoAprobado;
    @JsonProperty("tipoDesembolso")
    private String tipoDesembolso;
    @JsonProperty("tipoCuenta")
    private String tipoCuenta;
    @JsonProperty("numeroCuenta")
    private String numeroCuenta;
    @JsonProperty("billeteraMovil")
    private String billeteraMovil;
    @JsonProperty("entidadBancaria")
    private String entidadBancaria;
    @JsonProperty("diaDePago")
    private Integer diaDePago;
    @JsonProperty("simulacion")
    private String simulacion;
    @JsonProperty("tipoFormula")
    private String tipoFormula;
    @JsonProperty("lineaNegocio")
    private LineaNegocioDto lineaNegocio;
}
