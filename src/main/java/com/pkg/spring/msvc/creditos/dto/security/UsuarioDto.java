package com.pkg.spring.msvc.creditos.dto.security;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;



@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "nombreCompleto",
        "identificacion",
        "celular",
        "email",
        "userName",
        "password",
        "tipoUsuario"
})
@Getter @Setter
@Builder
public class UsuarioDto {
    @NotNull(message = "No se encontro la propiedad nombreCompleto")
    @NotEmpty(message = "el nombre no debe estar vacio")
    @JsonProperty("nombreCompleto")
    private String nombreCompleto;
    @NotNull(message = "No se encontro la propiedad identificacion")
    @NotEmpty(message = "la identificacion no debe estar vacio")
    @JsonProperty("identificacion")
    private String identificacion;
    @NotNull(message = "No se encontro la propiedad celular")
    @NotEmpty(message = "el celular no debe estar vacio")
    @JsonProperty("celular")
    private String celular;
    @NotNull(message = "No se encontro la propiedad email")
    @Email(message = "No es un email valido")
    @JsonProperty("email")
    private String email;
    @NotNull(message = "No se encontro la propiedad userName")
    @NotEmpty(message = "el userName no debe estar vacio")
    @JsonProperty("userName")
    private String userName;
    @NotNull(message = "No se encontro la propiedad password")
    @NotEmpty(message = "el password no debe estar vacio")
    @JsonProperty("password")
    private String password;
    @NotNull(message = "No se encontro la propiedad tipoUsuario")
    @NotEmpty(message = "el tipoUsuario no debe estar vacio")
    @JsonProperty("tipoUsuario")
    private String tipoUsuario;

    @JsonProperty("rolesUsuario")
    private Long[] rolesUsuario;
}
