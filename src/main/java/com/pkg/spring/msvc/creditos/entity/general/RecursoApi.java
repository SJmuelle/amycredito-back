package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "gen_recurso_entidad")//, schema = "credit")
public class RecursoApi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "codigo")
    private Long id;

    @Column(name = "codigo_api",length = 50)
    private String api;

    @Column(name = "codigo_entidad",length = 50)
    private String entidad;

    @Column(name = "nombre_propiedad",length = 50)
    private String campo;

    @Column(name = "codigo_propiedad",length = 50)
    private String propiedad;

    @Column(name = "tipo",length = 10)
    private String tipo;

    @Column(name = "orden" )
    private int orden;
}
