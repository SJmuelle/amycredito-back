package com.pkg.spring.msvc.creditos.entity.credit;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder


//@Entity
//@Table(name = "sol_estados_credito")///, schema = "credit")
public class EstadosCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "estado_credito")
    private String id;

    @Column(name = "nombre_estado_credito")
    private String nombre;

}
