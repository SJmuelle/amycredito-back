package com.pkg.spring.msvc.creditos.entity.general;

import com.pkg.spring.msvc.creditos.entity.general.IdClass.CiudadId;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "gen_ciudades")//, schema = "credit")
public class Ciudad {
    @Id
    @Column(name = "ciudad_id", length = 20)
    private String id;

    @NotNull
    @Column(name = "nombre", length = 60)
    private String nombre;
    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "departamento_id",  referencedColumnName = "departamento_id")
    private Departamento departamento;

}
