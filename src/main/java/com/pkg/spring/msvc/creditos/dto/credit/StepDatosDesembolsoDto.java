package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "tipoDesembolso",
        "tipoCuenta",
        "numeroCuneta",
        "billeteraMovil",
        "diaDePago",
        "tipoFormula",
        "simulacion"
})
@Getter @Setter
@Builder
public class StepDatosDesembolsoDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;

    @NotEmpty(message = "El tipo de desembolso no pueder estar vacio")
    @NotNull(message = "Debe ingresar el tipo de desembolso")
    @JsonProperty("tipoDesembolso")
    private String tipoDesembolso;

    @NotEmpty(message = "El tipo de cuenta no pueder estar vacio")
    @NotNull(message = "Debe ingresar el tipo de cuenta")
    @JsonProperty("tipoCuenta")
    private String tipoCuenta;

    @NotEmpty(message = "El numero de cuenta no pueder estar vacio")
    @NotNull(message = "Debe ingresar el numero de cuenta")
    @JsonProperty("numeroCuenta")
    private String numeroCuenta;

    @NotEmpty(message = "La billetera movil no pueder estar vacio")
    @NotNull(message = "Debe ingresar la billetera movil")
    @JsonProperty("billeteraMovil")
    private String billeteraMovil;
    @NotNull(message = "Debe ingresar los dias de pago")
    @JsonProperty("diaDePago")
    private Integer diaDePago;
    @NotEmpty(message = "El codigo de tipo de simulacion SC=CLiente /  SF=Fabrica")
    @NotNull(message = "Debe ingresar el tipo simulacion")
    @JsonProperty("simulacion")
    private String simulacion;
    @JsonProperty("tipoFormula")
    private String tipoFormula;
}
