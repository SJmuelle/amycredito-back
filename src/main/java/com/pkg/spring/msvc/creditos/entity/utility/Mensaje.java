package com.pkg.spring.msvc.creditos.entity.utility;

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
@Table(name = "gen_envio_mensaje")
public class Mensaje {

    @Id
    @Column(name = "envio_mensaje_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "email",nullable = false, length = 70)
    private String email;
    @Column(name = "asunto_correo",nullable = false, length = 40)
    private String asuntoCorreo;
    @Column(name = "numero_intento")
    private Integer numeroIntento = 0;
    @Column(name = "aplica_html")
    private Boolean aplicaHtml= false;
    @Column(name = "nombre_plantilla", length = 100)
    private String nombrePlantilla;
    @Column(name = "aplica_parametro")
    private Boolean aplicaParametro= false;
    @Column(name = "parametros")
    private String parametros;
    @Column(name = "estado_envio")
    private String estado;
    @Column(name = "aplica_adjunto")
    private Boolean aplicaAdjunto= false;
    @Column(name = "archivos")
    private String archivos;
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
