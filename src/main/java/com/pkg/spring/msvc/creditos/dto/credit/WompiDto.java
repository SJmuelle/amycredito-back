package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.util.List;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "documento",
        "tipoPago",
        "valorPago",
        "cuotas"
})
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WompiDto {
    @NotEmpty(message = "La identificacion no puede estar vacio")
    @NotNull(message = "La identificacion no puede estar nula")
    @JsonProperty("identificacion")
    private String identificacion;
    @NotEmpty(message = "El tipo pago no puede estar vacio")
    @NotNull(message = "El tipo pago no puede estar nula")
    private String tipoPago;
    private double valorPago;
    private List<String> cuotas;

}
