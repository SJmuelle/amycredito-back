package com.pkg.spring.msvc.creditos.entity.credit;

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
@Table(name = "sol_archivos_creditos")
public class ArchivoSolicitud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "archivo_credito_id")
    private Long id;
    @Column(name = "linea_negocio_id")
    private Long lineaNegocio;
    @Column(name = "nro_credito")
    private Long numeroCredito;
    @Column(name = "tipo_tercero", length = 2)
    private String tipoTercero;
    @Column(name = "archivo_digital_id")
    private Long archivoDigital;
    @Column(name = "nombre_documento")
    private String nombreDocumento;
    @Column(name = "extension_archivo")
    private String extensionArchivo;
    @Column(name = "ruta_base")
    private String rutaBase;
    @Column(name = "ruta_archivo")
    private String rutaArchivo;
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
