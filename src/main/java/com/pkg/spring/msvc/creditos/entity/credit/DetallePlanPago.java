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
@Table(name = "sol_detalle_plan_pagos")
public class DetallePlanPago {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detalle_plan_pago_id")
    private Long detallePlanPagoId;
    @Column(name = "plan_pago_id")
    private Long planPagoId;
    @Column(name = "linea_negocio_id")
    private Long lineaNegocio;
    @Column(name = "nro_credito")
    private Long numeroCredito;
    @Column(name = "nro_plan_pago")
    private int item;
    @Column(name = "fecha_pago")
    private Date fechaDePago;
    @Column(name = "saldo_inicial")
    private Double saldoInicial;
    @Column(name = "valor_interes")
    private Double valorInteres;
    @Column(name = "saldo_capital")
    private Double saldoCapital;
    @Column(name = "cuota_manejo")
    private Double cuotaManejo;
    @Column(name = "valor_seguro")
    private Double valorSeguro;
    @Column(name = "valor_cuota")
    private Double valorCuota;
    @Column(name = "saldo_final")
    private Double saldoFinal;
    @Column(name = "estado_cuota", length = 3)
    private String estadoCuota = Constants.EstadoCuota.PENDIENTE_X_PAGAR;
    @Column(name = "valor_saldo_cuota")
    private Double valorSaldoCuota;
    @Column(name = "valor_abono_cuota")
    private Double valorAbonoCuota; 
    @Column(name = "fecha_pago_cuota")
    private Date fechaPagoCuota;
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
    @Column(name = "dias_mora")
    private Integer diasMora = 0;

}
