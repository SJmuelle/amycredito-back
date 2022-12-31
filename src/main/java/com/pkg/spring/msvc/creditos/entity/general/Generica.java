package com.pkg.spring.msvc.creditos.entity.general;

import com.pkg.spring.msvc.creditos.entity.general.IdClass.GenericId;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Primary;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "gen_generic")//, schema = "credit")
@IdClass(GenericId.class)
public class Generica {
    @Id
    @Column(name = "codigo_tabla", length = 30)
    private String table;

    @Id
    @Column(name = "codigo_opcion", length = 30)
    private String code;

    @Column(name = "referencia", length = 50)
    private String referencia;

    @Column(name = "descripcion", length = 150)
    private String descripcion;

    @Column(name = "data", length = 150)
    private String data;

    @Column(name = "orden" )
    private int orden;
}
