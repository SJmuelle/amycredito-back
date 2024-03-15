package com.pkg.spring.msvc.creditos.entity.finanza;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "fin_causacion_credito")///, schema = "credit")
public class CausacionCredito {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_causacion")
    private Long numeroCausacion;
    @Column(name = "nro_credito")
    private Long nroCredito;
    @Column(name = "tipo_proceso")
    private String tipoProceso;
    @Column(name = "cuenta_contable")
    private String cuentaContable;
    @Column(name = "valor_debito")
    private double valorDebito;
    @Column(name = "valor_credito")
    private double valorCredito;
    @Column(name = "enviado")
    private String enviado;
}
