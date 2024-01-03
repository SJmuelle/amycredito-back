package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "lineaNegocio",
        "numeroSolicitud",
        "simulacion",
        "idSimulacion",
        "monto",
        "plazo",
        "diaDePago",
        "FechaPago",
        "tasaInteres",
        "tipoFormula"
})
@Getter @Setter
@Builder
public class DatosPlanPagoDto {

    @NotNull(message = "La linea de negocio no puede estar vacio")
    @JsonProperty("lineaNegocio")
    public Long lineaNegocio;
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @NotNull(message = "La simulacion no puede estar vacio")
    @JsonProperty("simulacion")
    private String simulacion;

    @JsonProperty("idSimulacion")
    private Long idSimulacion;
    @NotNull(message = "Debe ingresar el monto")
    @JsonProperty("monto")
    private Double monto;
    @NotNull(message = "Debe ingresar el plazo")
    @JsonProperty("plazo")
    private Integer plazo;
    @NotNull(message = "Debe ingresar el dia de pago (5,20)")
    @JsonProperty("diaDePago")
    private Integer diaDePago;
    @JsonProperty("FechaPago")
    private Date FechaPago;
    @JsonProperty("tasaInteres")
    private Double tasaInteres;
    @JsonProperty("tipoFormula")
    private String tipoFormula;
}
