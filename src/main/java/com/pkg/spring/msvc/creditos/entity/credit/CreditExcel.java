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
@Table(name = "sol_creditos_excel")///, schema = "credit")
public class CreditExcel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_credito")
    private Long numeroCredito;
    @Column(name = "nombre_completo", length = 200)
    private String nombreCompleto;
    @Column(name = "telefono", length = 20)
    private String telefono;
    @Column(name = "fecha")
    private Date fecha;
    @Column(name = "tiempo_proyectado")
    private int tiempoProyectado;
    @Transient
    private int tiempoTranscurido;
    @Column(name = "valor_credito")
    private Double valorCredito;
    @Column(name = "tasa_interes")
    private Double tasaInteres;
    @Column(name = "valor_interes")
    private Double valorInteres;
    @Column(name = "valor_cuota")
    private Double valorCuota;
    @Column(name = "valor_abono")
    private Double valorAbono;
    @Column(name = "valor_total")
    private Double valorTotal;
    @Column(name = "valor_saldo")
    private Double valorSaldo;
    @Column(name = "observacion", length = 500)
    private String observacion;
}
