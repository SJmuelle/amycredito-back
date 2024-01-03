package com.pkg.spring.msvc.creditos.entity.credit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_simulacion")///, schema = "credit")
public class Simulacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_simulacion")
    private Long numeroSimulacion;

    @Column(name = "plazo")
    private int plazo;

    @Column(name = "monto")
    private Double monto = Double.valueOf(0);

    @Column(name = "tipo_formula_id",length = 10)
    private String tipoFormula;

    @Column(name = "valor_cuota",length = 25, precision = 3)
    private Double valorCuota = Double.valueOf(0);

    @Column(name = "step_formulario")
    private int stepFormulario = 1;
    @Column(name = "dia_de_pago")
    private Integer diaDePago;

    @Column(name = "tipo_simulacion")
    private String tipoSimulacion;

    @Column(name = "line_negocio_id" )
    private Long lineaNegocio;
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
