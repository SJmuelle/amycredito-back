package com.pkg.spring.msvc.creditos.dto.general;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "id",
        "nombre",
})
public class BancosDto {

    @NotEmpty(message = "El codigo de la entidad bancaria es requerido.")
    @JsonProperty("id")
    private String id;
    @NotEmpty(message = "El nombre de la entidad bancaria es requerido.")
    @JsonProperty("nombre")
    private String nombre;
}
