package com.pkg.spring.msvc.creditos.entity.general;

import com.pkg.spring.msvc.creditos.entity.general.IdClass.GenericId;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Primary;

import java.time.LocalDateTime;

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
