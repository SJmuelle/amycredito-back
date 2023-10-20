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
        "tipoTercero",
        "primerNombre",
        "segundoNombre",
        "primerApellido",
        "segundoApellido",
        "celular",
        "correoReferencia",
        "tipoReferencia",
        "parentesco"
})
@Getter @Setter
@Builder
public class StepDatosReferenciaDto {

    @NotNull(message = "Debe ingresar el numero de solicitud")
    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;

    @NotEmpty(message = "El tipo tercero no pueder estar vacio")
    @NotNull(message = "Debe ingresar el  tipo tercero ")
    @JsonProperty("tipoTercero")
    private String tipoTercero;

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

    @NotEmpty(message = "El celular no pueder estar vacio")
    @NotNull(message = "Debe ingresar el celular")
    @JsonProperty("celular")
    private String celular;

    @NotEmpty(message = "El correo no pueder estar vacio")
    @NotNull(message = "Debe ingresar el correo ")
    @JsonProperty("correoReferencia")
    private String correoReferencia;

    @NotEmpty(message = "El tipo referencia no pueder estar vacio")
    @NotNull(message = "Debe ingresar el  tipo referencia ")
    @JsonProperty("tipoReferencia")
    private String tipoReferencia;

    @JsonProperty("nombreTipoReferencia")
    private String nombreTipoReferencia;
    @JsonProperty("colorTipoReferencia")
    private String colorTipoReferencia;
    @JsonProperty("idReferencia")
    private Long idReferencia;

    @NotNull(message = "Debe ingresar el parentesco")
    @JsonProperty("parentesco")
    private String parentesco;
}
