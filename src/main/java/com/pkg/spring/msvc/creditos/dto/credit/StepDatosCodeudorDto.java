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
        "identificacion",
        "primerNombre",
        "segundoNombre",
        "primerApellido",
        "segundoApellido",
        "fechaNacimiento",
        "departamentoNacimiento",
        "ciudadNacimiento",
        "fechaExpedicion",
        "departamentoExpedicion",
        "ciudadExpedicion",
        "correoContacto",
        "celularContacto",
        "telefonoContacto",
        "dptoResidenciaContacto",
        "ciudadResidenciaContacto",
        "barrioResidenciaContacto",
        "direccionResidenciaContacto",
        "actividadEconomica",
        "empresa",
        "tipoContrato",
        "cargo",
        "salario",
        "descipcionActividadEconomica"
})
@Getter
@Setter
@Builder
public class StepDatosCodeudorDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;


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

    @NotEmpty(message = "La fecha de necimiento no puede estar vacia")
    @JsonProperty("fechaNacimiento")
    public String fechaNacimiento;

    @NotEmpty(message = "El departamento de necimiento no puede estar vacio")
    @JsonProperty("departamentoNacimiento")
    public String departamentoNacimiento;

    @NotEmpty(message = "El ciudad de necimiento no puede estar vacio")
    @JsonProperty("ciudadNacimiento")
    public String ciudadNacimiento;

    @NotEmpty(message = "La fecha de expedición no puede estar vacia")
    @JsonProperty("fechaExpedicion")
    public String fechaExpedicion;

    @NotEmpty(message = "El departamento de expedición no puede estar vacio")
    @JsonProperty("departamentoExpedicion")
    public String departamentoExpedicion;

    @NotEmpty(message = "El ciudad de expedición no puede estar vacio")
    @JsonProperty("ciudadExpedicion")
    public String ciudadExpedicion;

    @NotEmpty(message = "El correo del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar el correo del contacto")
    @JsonProperty("correoContacto")
    private String correoContacto;

    @NotEmpty(message = "El celular del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar el celular del contacto")
    @JsonProperty("celularContacto")
    private String celularContacto;

    @NotNull(message = "Debe ingresar el telefono del contacto")
    @JsonProperty("telefonoContacto")
    private String telefonoContacto;

    @NotEmpty(message = "El departamento residencia del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar el departamento residencia del contacto")
    @JsonProperty("dptoResidenciaContacto")
    private String dptoResidenciaContacto;

    @NotEmpty(message = "El ciudad de residencia del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar la ciudad de residencia del contacto")
    @JsonProperty("ciudadResidenciaContacto")
    private String ciudadResidenciaContacto;

    @NotNull(message = "Debe ingresar el barrio del contacto")
    @JsonProperty("barrioResidenciaContacto")
    private long barrioResidenciaContacto;

    @NotEmpty(message = "La direccion del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar La direccion del contacto")
    @JsonProperty("direccionResidenciaContacto")
    private String direccionResidenciaContacto;

    @NotNull(message = "Debe ingresar el actividad economica")
    @JsonProperty("actividadEconomica")
    private String actividadEconomica;

    @NotNull(message = "Debe ingresar la empresa del contacto")
    @JsonProperty("empresa")
    private String empresa;

    @NotNull(message = "Debe ingresar el tipo de contrato")
    @JsonProperty("tipoContrato")
    private String tipoContrato;

    @NotNull(message = "Debe ingresar el cargo")
    @JsonProperty("cargo")
    private String cargo;

    @NotNull(message = "Debe ingresar el salario")
    @JsonProperty("salario")
    private Integer salario;

    @NotNull(message = "Debe ingresar el valor del egreso")
    @JsonProperty("descipcionActividadEconomica")
    private String descipcionActividadEconomica;
}
