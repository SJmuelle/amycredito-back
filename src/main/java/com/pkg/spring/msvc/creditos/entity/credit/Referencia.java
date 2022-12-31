package com.pkg.spring.msvc.creditos.entity.credit;


import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_referencia")///, schema = "credit")
public class Referencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_referencia")
    private Long idRerefencia;

    @Column(name = "nro_credito")
    private Long numeroSolicitud;

    @Column(name = "documento", length = 20)
    private String identificacion;

    @Column(name = "primer_nombre", length = 50)
    private String primerNombre;

    @Column(name = "segundo_nombre", length = 50)
    private String segundoNombre;

    @Column(name = "primer_apellido", length = 50)
    private String primerApellido;

    @Column(name = "segundo_apellido", length = 50)
    private String segundoApellido;

    @Column(name = "correo_electronico", length = 70)
    private String email;

    @Column(name = "celular", length = 30)
    private String celular;

    @Column(name = "tipo_referencia", length = 10)
    private String tipoReferencia;

    @Column(name = "parentesco", length = 40)
    private String parentesco;

    @Column(name = "estado", length = 5)
    private String estado;
}
