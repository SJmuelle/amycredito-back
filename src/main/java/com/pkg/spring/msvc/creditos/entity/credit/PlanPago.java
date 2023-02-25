package com.pkg.spring.msvc.creditos.entity.credit;

import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_plan_pagos")
public class PlanPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "plan_pago_id")
    private Long planPagoId;
    @Column(name = "linea_negocio_id")
    private Long lineaNegocio;
    @Column(name = "nro_credito")
    private Long numeroCredito;
    @Column(name = "numero_cuotas")
    private int numeroCuotas;
    @Column(name = "estado_registro", length = 2)
    private String estadoReg = Constants.EstadoReg.REG_ACTIVO;
    @NotNull
    @Column(name = "usuario_creacion", length = 60,nullable = false)
    private String usuarioCreacion ;
    @NotNull
    @Basic(optional = false)
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Column(name = "usuario_actualizacion", length = 60)
    private String usuarioActualizacion ;
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

}
