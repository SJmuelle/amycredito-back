package com.pkg.spring.msvc.creditos.entity.finanza;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "fin_interfaz_integracion")///, schema = "credit")
public class InterfazIntegracion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "interfaz_id")
    private Long interfazId;

    @Column(name = "CAUSAC_PRESTAMO_CUENTA_DEBITO", length = 50)
    private String prestamoCuentaDebito;
    @Column(name = "CAUSAC_PRESTAMO_CUENTA_CREDITO", length = 50)
    private String prestamoCuentaCredito;
    @Column(name = "CAUSAC_INTERES_CUENTA_DEBITO", length = 50)
    private String interesCuentaDebito;
    @Column(name = "CAUSAC_INTERES_CUENTA_CREDITO", length = 50)
    private String interesCuentaCredito;
    @Column(name = "ABONO_CAPITAL_CUENTA_DEBITO", length = 50)
    private String abonoCapitalDebito;
    @Column(name = "ABONO_CAPITAL_CUENTA_CREDITO", length = 50)
    private String abonoCapitalCredito;
    @Column(name = "ABONO_INTERES_CUENTA_DEBITO", length = 50)
    private String abonoInteresDebito;
    @Column(name = "ABONO_INTERES_CUENTA_CREDITO", length = 50)
    private String abonoInteresCredito;
}
