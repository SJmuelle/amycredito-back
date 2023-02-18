package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder


@Entity
@Table(name = "gen_tipo_formula")
public class TipoFormula {
    @Id
    @Column(name = "tipo_formula_id")
    private String tipoFormulaId;
    @Column(name = "nombre_tipo_formula")
    private String tipoFormula;
    @Column(name = "tasa_interes")
    private int tasaInteres;
    @Column(name = "porcentaje_interes")
    private double porcentajeInteres;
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
