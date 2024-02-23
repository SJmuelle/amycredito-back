package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "gen_entidad_bancaria")
public class EntidadBancaria {
    @Id
    @Column(name = "entidad_bancaria_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "codigo_banco", nullable = false,unique = true)
    private String codigoBanco;

    @Column(name = "entidad_bancaria", nullable = false)
    private String entidadBancaria;

    @Column(name = "estado_registro", length = 2)
    private String estadoReg = "A";
    @NotNull
    @Column(name = "usuario_creacion", length = 60,nullable = false)
    private String usuarioCreacion ;
    @NotNull
    @Basic(optional = false)
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    @Column(name = "usuario_actualizacion", length = 60)
    private String usuarioActualizacion ;
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;


}
