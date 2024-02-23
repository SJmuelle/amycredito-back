package com.pkg.spring.msvc.creditos.entity.credit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_creditos")///, schema = "credit")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_credito")
    private Long numeroCredito;

    @Column(name = "documento", length = 20)
    private String identificacion;

    @Column(name = "periodo", length = 20)
    private String periodo;

    private int plazo;

    private Double valorSolicitado = Double.valueOf(0);

    @Column(name = "monto_aprobado")
    private Double monto = Double.valueOf(0);

    @Column(name = "valor_cuota",length = 25, precision = 3)
    private Double valorCuota = Double.valueOf(0);

    private Double ingreso = Double.valueOf(0);

    private Double egreso = Double.valueOf(0);

    @Column(name = "step_formulario")
    private int stepFormulario = 1;


    @Column(name = "estado_credito")
    private String estadoCredito = Constants.EstadoCredito.EN_PROCESO;

    @Column(name = "comentario_solcitud")
    private String comentario;

    @Column(name = "tipo_formula_id",length = 10)
    private String tipoFormula;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "line_negocio_id", referencedColumnName = "linea_negocio_id" )
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private LineaNegocio lineaNegocio;
    @Column(name = "estado_registro", length = 2)
    private String estadoReg = "A";
    @Column(name = "usuario_creacion", length = 60,nullable = false)
    private String usuarioCreacion ;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Column(name = "usuario_actualizacion", length = 60)
    private String usuarioActualizacion ;
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
    @Column(name = "dia_de_pago")
    private Integer diaDePago;
    @Column(name = "tipo_simulacion")
    private String tipoSimulacion;
    @Column(name = "motivo_rechazo")
    private String motivoRechazo;

    @Column(name = "numero_pagare")
    private Long nroPagare;
    @Column(name = "numero_simulacion")
    private Long nroSimuacion;

}
