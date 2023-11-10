package com.pkg.spring.msvc.creditos.entity.security;

import com.pkg.spring.msvc.creditos.entity.general.StepCredito;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter
@Entity(name = "usr_roles_steps")
public class RolStep {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rol_id")
    private Rol rol;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_credito_id")
    private StepCredito stepCredito;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_anterior_id")
    private StepCredito stepAnterior;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "step_sgt_id")
    private StepCredito stepSiguiente;

    @Column(name = "estado",length = 5)
    private String estado;
}
