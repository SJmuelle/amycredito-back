package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.Date;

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


    @JsonProperty("primerNombre")
    public String primerNombre;

    @JsonProperty("segundoNombre")
    public String segundoNombre;

    @JsonProperty("primerApellido")
    public String primerApellido;

    @JsonProperty("segundoApellido")
    public String segundoApellido;

    @JsonProperty("nombreCompleto")
    public String nombreCompleto;
    @JsonProperty("correoContacto")
    private String correoContacto;

    @JsonProperty("celularContacto")
    private String celularContacto;

    @NotEmpty(message = "La direccion del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar La direccion del contacto")
    @JsonProperty("direccionResidenciaContacto")
    private String direccionResidenciaContacto;

    @NotEmpty(message = "La ciudad de Residencia del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar La ciudad de Residencia  del contacto")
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
    private Long entidadBancaria;

    @JsonProperty("tipoFormula")
    private String tipoFormula;
    @JsonProperty("periodo")
    private String periodo;
    @JsonProperty("fechaCredito")
    private Date fechaCredito;

    @JsonProperty("diaDePago")
    private Integer diaDePago;
}
