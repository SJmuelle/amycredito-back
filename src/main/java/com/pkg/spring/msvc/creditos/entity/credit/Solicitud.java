package com.pkg.spring.msvc.creditos.entity.credit;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_creditos")///, schema = "credit")
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_credito")
    private Long numeroCredito;

    @Column(name = "documento", length = 20)
    private String identificacion;

    private int plazo;

    private Double valorSolicitado;

    private Double monto;

    @Column(name = "valor_cuota",length = 25, precision = 3)
    private Double valorCuota;

    private Double ingreso;

    private Double egreso;
}
