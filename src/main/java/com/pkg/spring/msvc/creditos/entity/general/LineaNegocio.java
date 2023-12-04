package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder


@Entity
@Table(name = "gen_linea_negocio")
public class LineaNegocio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "linea_negocio_id")
    private Long id;
    @Column(name = "linea_negocio", length = 60)
    private String nombre;
    @Column(name = "tipo_formula_id", length = 10)
    private String tipoFormula;
    @Column(name = "estado_registro", length = 2)
    private String estadoReg = "A";
    @Column(name = "tipo_opcion")
    private Long tipoOpcion;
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
