package com.pkg.spring.msvc.creditos.entity.credit;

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
@Table(name = "sol_pagares")
public class Pagare {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pagare_id")
    private Long pagareId;
    @Column(name = "linea_negocio_id")
    private Long lineaNegocio;
    @Column(name = "nro_credito")
    private Long numeroCredito;
    @Column(name = "fecha_pagare")
    private Date fechaPagare;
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
