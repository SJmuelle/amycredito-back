package com.pkg.spring.msvc.creditos.entity.credit;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;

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

    private Double valorSolicitado = Double.valueOf(0);

    @Column(name = "monto_aprobado")
    private Double monto = Double.valueOf(0);

    @Column(name = "valor_cuota",length = 25, precision = 3)
    private Double valorCuota = Double.valueOf(0);

    private Double ingreso = Double.valueOf(0);

    private Double egreso = Double.valueOf(0);

    @Column(name = "step_formulario")
    private int stepFormulario = 1;

    @Column(name = "estado_registro")
    private String estadoReg = "A";

    @Value("EP")
    @Column(name = "estado_credito")
    private String estadoCredito;

    @Column(name = "comentario_solcitud")
    private String comentario;
}
