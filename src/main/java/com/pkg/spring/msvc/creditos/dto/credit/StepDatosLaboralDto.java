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
        "actividadEconomica",
        "empresa",
        "tipoContrato",
        "cargo",
        "salario",
        "valorPension",
        "motivoPensionado",
        "valorActividad",
        "descipcionActividadEconomica",
        "otrosIngreso",
        "egresos"
})
@Getter @Setter
@Builder
public class StepDatosLaboralDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;

    @NotEmpty(message = "El actividad economica no pueder estar vacio")
    @NotNull(message = "Debe ingresar el actividad economica")
    @JsonProperty("actividadEconomica")
    private String actividadEconomica;

    @NotEmpty(message = "El barrio del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar el barrio del contacto")
    @JsonProperty("empresa")
    private String empresa;

    @NotEmpty(message = "El tipo de contrato no pueder estar vacio")
    @NotNull(message = "Debe ingresar el tipo de contrato")
    @JsonProperty("tipoContrato")
    private String tipoContrato;

    @NotEmpty(message = "El cargo no pueder estar vacio")
    @NotNull(message = "Debe ingresar el cargo")
    @JsonProperty("cargo")
    private String cargo;

    @NotNull(message = "Debe ingresar el salario")
    @JsonProperty("salario")
    private Integer salario;

    @NotNull(message = "Debe ingresar el valor de la pension")
    @JsonProperty("valorPension")
    private Integer valorPension;

    @NotEmpty(message = "El motivo de pension no pueder estar vacio")
    @NotNull(message = "Debe ingresar el motivo de pension")
    @JsonProperty("motivoPensionado")
    private String motivoPensionado;

    @NotNull(message = "Debe ingresar el barrio del contacto")
    @JsonProperty("valorActividad")
    private Integer  valorActividad;

    @NotNull(message = "Debe ingresar el valor del ingresos")
    @JsonProperty("ingresos")
    private Integer  ingreso;

    @NotNull(message = "Debe ingresar el valor del egreso")
    @JsonProperty("egresos")
    private Integer  egreso;

    @NotEmpty(message = "El valor del egreso no pueder estar vacio")
    @NotNull(message = "Debe ingresar el valor del egreso")
    @JsonProperty("descipcionActividadEconomica")
    private String  descipcionActividadEconomica;
}
