package com.pkg.spring.msvc.creditos.entity.general;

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
    @Column(name = "estado_registro", length = 2)
    private String estadoReg = "A";
    @Column(name = "usuario_creacion", length = 60,nullable = false)
    private String usuarioCreacion ;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();

    @Column(name = "usuario_actualizacion", length = 60)
    private String usuarioActualizacion ;
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;
}
