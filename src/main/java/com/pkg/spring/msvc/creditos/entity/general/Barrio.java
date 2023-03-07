package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "gen_barrios")//, schema = "credit")
public class Barrio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "barrio_id")
    private Long id;
    @NotNull
    @Column(name = "nombre", length = 60)
    private String nombre;
    @Column(name = "ciudad_id")
    private String ciudadId;


}
