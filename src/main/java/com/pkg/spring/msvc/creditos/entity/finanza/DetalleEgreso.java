package com.pkg.spring.msvc.creditos.entity.finanza;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "fin_detalle_egreso")///, schema = "credit")
public class DetalleEgreso {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detalle_egreso_id")
    private Long detalleEgresoId;
    @Column(name = "nro_egreso")
    private Long numeroEgreso;
    @Column(name = "documento", length = 20)
    private String identificacion;
    @Column(name = "nro_item")
    private int item;
    @Column(name = "documento_referencia")
    private String referencia;
    @Column(name = "tipo_detalle_egreso")
    private String tipo;
    @Column(name = "fecha_egreso")
    private Date fechaEgreso = new Date();
    @Column(name = "valor_detalle_egreso")
    private Double valorDetalleEgreso;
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
