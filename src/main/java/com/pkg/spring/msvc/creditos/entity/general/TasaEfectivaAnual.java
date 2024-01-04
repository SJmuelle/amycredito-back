package com.pkg.spring.msvc.creditos.entity.general;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@Entity(name = "gen_tasa_efectiva_anual")
public class TasaEfectivaAnual {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tasa_efectiva_anual_id")
    private Long id;
    @Column(name = "periodo", length = 20)
    private String periodo;
    @Column(name = "anno")
    private int anno;
    @Column(name = "mes")
    private int mes;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo_formula_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
    private TipoFormula tipoFormula;
    @Column(name = "tasa_efectiva_anual")
    private double tasaEfectivaAnual = Double.valueOf(0);
    @Column(name = "tasa_interes")
    private double tasaInteres = Double.valueOf(0);
    @Column(name = "tasa_porcentaje")
    private double tasaPorcentaje = Double.valueOf(0);
    @Column(name = "tasa_interes_mora")
    private double tasaInteresMora = Double.valueOf(0);
    @Column(name = "tasa_porcentaje_mora")
    private double tasaPorcentajeMora = Double.valueOf(0);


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
