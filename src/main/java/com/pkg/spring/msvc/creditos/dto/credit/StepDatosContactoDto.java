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
        "correoContacto",
        "celularContacto",
        "telefonoContacto",
        "dptoResidenciaContacto",
        "ciudadResidenciaContacto",
        "BarrioResidenciaContacto",
        "direccionResidenciaContacto"
})
@Getter
@Setter
@Builder
public class StepDatosContactoDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;

    @NotEmpty(message = "El correo del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar el correo del contacto")
    @JsonProperty("correoContacto")
    private String correoContacto;

    @NotEmpty(message = "El celular del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar el celular del contacto")
    @JsonProperty("celularContacto")
    private String celularContacto;

    @NotEmpty(message = "El telefono del contacto no pueder estar vacio")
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
    @JsonProperty("BarrioResidenciaContacto")
    private long barrioResidenciaContacto;

    @NotEmpty(message = "La direccion del contacto no pueder estar vacio")
    @NotNull(message = "Debe ingresar La direccion del contacto")
    @JsonProperty("direccionResidenciaContacto")
    private String direccionResidenciaContacto;


}
