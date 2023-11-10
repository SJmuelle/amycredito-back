package com.pkg.spring.msvc.creditos.entity.general;

import com.pkg.spring.msvc.creditos.entity.security.Usuario;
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
@Table(name = "gen_step_credito")///, schema = "credit")
public class StepCredito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "linea_negocio_id")
    private LineaNegocio lineaNegocio;

    @Column(name = "nombre_step_credito")
    private String nombre;

    @Column(name = "orden")
    private Integer orden;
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
