package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "tipoDesembolso",
        "tipoCuenta",
        "numeroCuneta",
        "billeteraMovil",
        "montoDesembolsado",
        "tasa",
        "plazo",
        "estadoCredito",
        "descripcion"
})
@Getter
@Setter
@Builder
public class DesembolsoDto {
}
