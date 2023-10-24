package com.pkg.spring.msvc.creditos.dto.credit;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
        "numeroSolicitud",
        "stepFormulario",
        "stepDatosBasico",
        "stepDatosContacto",
        "stepDatosLaboral",
        "stepDatosReferencia",
        "stepDatosCredito",
        "stepDatosDesembolso",
        "stepDatosFormaDePago",
        "stepDatosCodeudor"
})
@Getter @Setter
@Builder
public class InfoStepFormDto {
    @JsonProperty("numeroSolicitud")
    public Long numeroSolicitud;
    @JsonProperty("stepFormulario")
    public int stepFormulario;
    @JsonProperty("stepDatosBasico")
    public StepDatosBasicoDto stepDatosBasico;
    @JsonProperty("stepDatosContacto")
    public StepDatosContactoDto stepDatosContacto;
    @JsonProperty("stepDatosLaboral")
    public StepDatosLaboralDto stepDatosLaboral;
    @JsonProperty("stepDatosReferencia")
    public List<StepDatosReferenciaDto> stepDatosReferencia;
    @JsonProperty("stepDatosCredito")
    public StepDatosCreditoDto stepDatosCredito;
    @JsonProperty("stepDatosDesembolso")
    public StepDatosDesembolsoDto stepDatosDesembolso;
    @JsonProperty("stepDatosCredito")
    public StepDatosFormaDePagoDto stepDatosFormaDePago;

    @JsonProperty("stepDatosCodeudor")
    public StepDatosCodeudorDto stepDatosCodeudor;


    @JsonProperty("numeroSolicitud")
    public Long getNumeroSolicitud() {
        return numeroSolicitud;
    }

    @JsonProperty("numeroSolicitud")
    public void setNumeroSolicitud(Long numeroSolicitud) {
        this.numeroSolicitud = numeroSolicitud;
    }

    @JsonProperty("stepFormulario")
    public int getStepFormulario() {
        return stepFormulario;
    }

    @JsonProperty("stepFormulario")
    public void setStepFormulario(int stepFormulario) {
        this.stepFormulario = stepFormulario;
    }

    @JsonProperty("stepDatosBasico")
    public StepDatosBasicoDto getStepDatosBasico() {
        return stepDatosBasico;
    }

    @JsonProperty("stepDatosBasico")
    public void setStepDatosBasico(StepDatosBasicoDto stepDatosBasico) {
        this.stepDatosBasico = stepDatosBasico;
    }

    @JsonProperty("stepDatosContacto")
    public StepDatosContactoDto getStepDatosContacto() {
        return stepDatosContacto;
    }

    @JsonProperty("stepDatosContacto")
    public void setStepDatosContacto(StepDatosContactoDto stepDatosContacto) {
        this.stepDatosContacto = stepDatosContacto;
    }

    @JsonProperty("stepDatosLaboral")
    public StepDatosLaboralDto getStepDatosLaboral() {
        return stepDatosLaboral;
    }

    @JsonProperty("stepDatosLaboral")
    public void setStepDatosLaboral(StepDatosLaboralDto stepDatosLaboral) {
        this.stepDatosLaboral = stepDatosLaboral;
    }

    @JsonProperty("stepDatosReferencia")
    public List<StepDatosReferenciaDto> getStepDatosReferencia() {
        return stepDatosReferencia;
    }

    @JsonProperty("stepDatosReferencia")
    public void setStepDatosReferencia(List<StepDatosReferenciaDto> stepDatosReferencia) {
        this.stepDatosReferencia = stepDatosReferencia;
    }

    @JsonProperty("stepDatosCredito")
    public StepDatosCreditoDto getStepDatosCredito() {
        return stepDatosCredito;
    }

    @JsonProperty("stepDatosCredito")
    public void setStepDatosCredito(StepDatosCreditoDto stepDatosCredito) {
        this.stepDatosCredito = stepDatosCredito;
    }

    @JsonProperty("stepDatosDesembolso")
    public StepDatosDesembolsoDto getStepDatosDesembolso() {
        return stepDatosDesembolso;
    }

    @JsonProperty("stepDatosDesembolso")
    public void setStepDatosDesembolso(StepDatosDesembolsoDto stepDatosDesembolso) {
        this.stepDatosDesembolso = stepDatosDesembolso;
    }

    @JsonProperty("stepDatosFormaDePago")
    public StepDatosFormaDePagoDto getStepDatosFormaDePago() {
        return stepDatosFormaDePago;
    }

    @JsonProperty("stepDatosFormaDePago")
    public void setStepDatosFormaDePago(StepDatosFormaDePagoDto stepDatosFormaDePago) {
        this.stepDatosFormaDePago = stepDatosFormaDePago;
    }

}
