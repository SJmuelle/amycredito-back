package com.pkg.spring.msvc.creditos.dto.credit;



import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "lineNegocio",
        "idSimulacion",
        "primerNombre",
        "segundoNombre",
        "primerApellido",
        "segundoApellido",
        "fechaNacimiento",
        "departamentoNacimiento",
        "ciudadNacimiento",
        "fechaExpedicion",
        "departamentoExpedicion",
        "ciudadExpedicion"
})
@Getter @Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StepDatosBasicoDto {

    @JsonProperty("numeroSolicitud")
    public Long numeroSolicitud;

    @NotNull(message = "La linea de negocio no puede estar vacio")
    @JsonProperty("lineaNegocio")
    public Long lineaNegocio;

    @JsonProperty("idSimulacion")
    private Long idSimulacion;


    @JsonProperty("tipoIdentificacion")
    public String tipoIdentificacion;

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

    @JsonProperty("nombreCompleto")
    public String nombreCompleto;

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
}


