package com.pkg.spring.msvc.creditos.entity.general;

import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import com.pkg.spring.msvc.creditos.entity.general.StepCredito;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter
@Entity(name = "gen_steps_linea_negocio")
public class StepLineaNegocio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "linea_negocio_id")
    private LineaNegocio lineaNegocio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_credito_id")
    private StepCredito stepCredito;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_anterior_id")
    private StepCredito stepAnterior;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_sgt_id")
    private StepCredito stepSiguiente;

    @Column(name = "orden")
    private Integer orden;
    @Column(name = "estado",length = 5)
    private String estado;
}
