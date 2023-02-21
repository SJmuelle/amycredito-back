package com.pkg.spring.msvc.creditos.entity.finanza;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.sql.Date;
import java.time.LocalDateTime;

public class DetalleEgreso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_egreso")
    private Long numeroCredito;

    @Column(name = "documento", length = 20)
    private String identificacion;
    @Column(name = "fecha_egreso")
    private Date fechaEgreso;
    @Column(name = "valor_egreso")
    private Double valorEgreso;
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
}
