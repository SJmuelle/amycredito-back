package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "gen_departamentos" ) //, schema = "credit"*/)
public class Departamento {

    @Id
    @Column(name = "departamento_id", length = 20)
    private String id;
    @NotNull
    @Column(name = "nombre", length = 60)
    private String nombre;

}
