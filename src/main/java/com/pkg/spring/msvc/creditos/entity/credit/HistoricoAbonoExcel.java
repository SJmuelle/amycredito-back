package com.pkg.spring.msvc.creditos.entity.credit;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_historico_abono_excel")///, schema = "credit")
public class HistoricoAbonoExcel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_historico")
    private Long id;
    @Column(name = "nro_credito")
    private Long numeroCredito;
    @Column(name = "fecha")
    private Date fecha = new Date();
    @Column(name = "valor_abono")
    private Double valorAbono;
    @Column(name = "valor_total_abono")
    private Double valorTotalAbono;
    @Column(name = "valor_total")
    private Double valorTotal;
    @Column(name = "valor_saldo")
    private Double valorSaldo;
    @Column(name = "valor_total_saldo")
    private Double valorTotalSaldo;
    @Column(name = "observacion", length = 500)
    private String observacion;

}
