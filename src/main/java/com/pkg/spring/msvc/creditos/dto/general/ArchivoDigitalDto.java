package com.pkg.spring.msvc.creditos.dto.general;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "lineaNegocio",
        "categoriaArchivo",
        "nombreArchivo",
        "descripcion",
        "rutaArchivo",
        "visible",
        "requeridoCliente",
        "requeridoFabrica"
})
public class ArchivoDigitalDto {

    @NotNull(message = "Debe ingresar linea de negocio")
    @JsonProperty("lineaNegocio")
    private Long lineaNegocio;
    @NotNull(message = "Debe ingresar la categoria de archivo")
    @JsonProperty("categoriaArchivo")
    private Long categoriaArchivo;

    @NotNull(message = "Debe ingresar el nombre de archivo")
    @NotEmpty(message = "El nombre de archivo no debe estar vacio ")
    @JsonProperty("nombreArchivo")
    private String nombreArchivo;
    @NotNull(message = "Debe ingresar la descripcion")
    @NotEmpty(message = "La propiedad descripcion no debe estar vacio")
    @JsonProperty("descripcion")
    private String descripcion;
    @NotNull(message = "Debe ingresar la ruta de archivo")
    @NotEmpty(message = "La propiedad ruta de archivo no debe estar vacio")
    @JsonProperty("rutaArchivo")
    private String rutaArchivo;
    @NotNull(message = "Debe ingresar la visibilidad")
    @NotEmpty(message = "La propiedad de visibilidad no debe estar vacio")
    @JsonProperty("visible")
    private String visible;
    @NotNull(message = "Debe ingresar la propiedad requerido cliente")
    @NotEmpty(message = "La propiedad requerido cliente no debe estar vacio")
    @JsonProperty("requeridoCliente")
    private String requeridoCliente;
    @NotNull(message = "Debe ingresar la propiedad requerido fabrica")
    @NotEmpty(message = "La propiedad requerido fabrica no debe estar vacio")
    @JsonProperty("requeridoFabrica")
    private String requeridoFabrica;
}
