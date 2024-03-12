package com.pkg.spring.msvc.creditos.dto.finanza;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;


@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "prestamoCuentaDebito",
        "prestamoCuentaCredito",
        "interesCuentaDebito",
        "interesCuentaCredito",
        "abonoCapitalDebito",
        "abonoCapitalCredito",
        "abonoInteresDebito",
        "abonoInteresCredito",
})
@Getter
@Setter
@Builder
public class InterfazIntegracionDto {
    @JsonProperty("prestamoCuentaDebito")
    private String prestamoCuentaDebito;
    @JsonProperty("prestamoCuentaCredito")
    private String prestamoCuentaCredito;
    @JsonProperty("interesCuentaDebito")
    private String interesCuentaDebito;
    @JsonProperty("interesCuentaCredito")
    private String interesCuentaCredito;
    @JsonProperty("abonoCapitalDebito")
    private String abonoCapitalDebito;
    @JsonProperty("abonoCapitalCredito")
    private String abonoCapitalCredito;
    @JsonProperty("abonoInteresDebito")
    private String abonoInteresDebito;
    @JsonProperty("abonoInteresCredito")
    private String abonoInteresCredito;
}
