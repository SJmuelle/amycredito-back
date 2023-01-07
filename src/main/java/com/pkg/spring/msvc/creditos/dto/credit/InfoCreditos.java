package com.pkg.spring.msvc.creditos.dto.credit;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "identificacion",
        "nombreCompleto",
        "estadoCredito",
        "plazo",
        "valorSolicitado",
        "valorCuota",
        "montoAprobado"
})
@Getter @Setter
@Builder
public class InfoCreditos {

    @JsonProperty("numeroSolicitud")
    private Long numeroSolicitud;
    @JsonProperty("identificacion")
    private String identificacion;
    @JsonProperty("nombreCompleto")
    private String nombreCompleto;
    @JsonProperty("estadoCredito")
    private String estadoCredito;
    @JsonProperty("plazo")
    private Integer plazo;
    @JsonProperty("valorSolicitado")
    private Integer valorSolicitado;
    @JsonProperty("valorCuota")
    private Integer valorCuota;
    @JsonProperty("montoAprobado")
    private Integer montoAprobado;

    @JsonProperty("numeroSolicitud")
    public Long getNumeroSolicitud() {
        return numeroSolicitud;
    }

    @JsonProperty("numeroSolicitud")
    public void setNumeroSolicitud(Long numeroSolicitud) {
        this.numeroSolicitud = numeroSolicitud;
    }

    @JsonProperty("identificacion")
    public String getIdentificacion() {
        return identificacion;
    }

    @JsonProperty("identificacion")
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    @JsonProperty("nombreCompleto")
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    @JsonProperty("nombreCompleto")
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    @JsonProperty("estadoCredito")
    public String getEstadoCredito() {
        return estadoCredito;
    }

    @JsonProperty("estadoCredito")
    public void setEstadoCredito(String estadoCredito) {
        this.estadoCredito = estadoCredito;
    }

    @JsonProperty("plazo")
    public Integer getPlazo() {
        return plazo;
    }

    @JsonProperty("plazo")
    public void setPlazo(Integer plazo) {
        this.plazo = plazo;
    }

    @JsonProperty("valorSolicitado")
    public Integer getValorSolicitado() {
        return valorSolicitado;
    }

    @JsonProperty("valorSolicitado")
    public void setValorSolicitado(Integer valorSolicitado) {
        this.valorSolicitado = valorSolicitado;
    }

    @JsonProperty("valorCuota")
    public Integer getValorCuota() {
        return valorCuota;
    }

    @JsonProperty("valorCuota")
    public void setValorCuota(Integer valorCuota) {
        this.valorCuota = valorCuota;
    }

    @JsonProperty("montoAprobado")
    public Integer getMontoAprobado() {
        return montoAprobado;
    }

    @JsonProperty("montoAprobado")
    public void setMontoAprobado(Integer montoAprobado) {
        this.montoAprobado = montoAprobado;
    }
}
