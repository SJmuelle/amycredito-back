package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitudExcel",
        "tipoIdentificacion",
        "lineNegocio",
        "primerNombre",
        "segundoNombre",
        "primerApellido",
        "segundoApellido",
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DatosCreditoGoDto {

    @JsonProperty("numeroSolicitudExcel")
    public Long numeroSolicitudExcel;

    @NotNull(message = "La linea de negocio no puede estar vacio")
    @JsonProperty("lineaNegocio")
    public Long lineaNegocio;

    @JsonProperty("tipoIdentificacion")
    private String tipoIdentificacion;

    @NotEmpty(message = "La idenfificación no puede estar vacio")
    @JsonProperty("identificacion")
    public String identificacion;

    @NotEmpty(message = "El primer nombre no puede estar vacio")
    @JsonProperty("primerNombre")
    public String primerNombre;

    @JsonProperty("segundoNombre")
    public String segundoNombre;

    @NotEmpty(message = "El primer apallido no puede estar vacio")
    @JsonProperty("primerApellido")
    public String primerApellido;

    @JsonProperty("segundoApellido")
    public String segundoApellido;
    @JsonProperty("correoContacto")
    private String correoContacto;

    @JsonProperty("celularContacto")
    private String celularContacto;

    @NotEmpty(message = "La direccion del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar La direccion del contacto")
    @JsonProperty("direccionResidenciaContacto")
    private String direccionResidenciaContacto;

    @JsonProperty("ciudadResidenciaContacto")
    private String ciudadResidenciaContacto;

    @NotNull(message = "Debe ingresar el plazo")
    @JsonProperty("plazo")
    private Integer plazo;

    @NotNull(message = "Debe ingresar el monto a solicitar")
    @JsonProperty("monto")
    private Integer monto;

    @NotEmpty(message = "El tipo de desembolso no pueder estar vacio")
    @NotNull(message = "Debe ingresar el tipo de desembolso")
    @JsonProperty("tipoDesembolso")
    private String tipoDesembolso;

    @NotNull(message = "Debe ingresar el tipo de cuenta")
    @JsonProperty("tipoCuenta")
    private String tipoCuenta;

    @NotNull(message = "Debe ingresar el numero de cuenta")
    @JsonProperty("numeroCuenta")
    private String numeroCuenta;

    @NotNull(message = "Debe ingresar el numero de cuenta")
    @JsonProperty("entidadBancaria")
    private String entidadBancaria;

    @JsonProperty("tipoFormula")
    private String tipoFormula;


}
