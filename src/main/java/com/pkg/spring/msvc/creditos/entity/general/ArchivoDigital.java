package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "gen_archivo_digital")
public class ArchivoDigital {
    @Id
    @Column(name = "archivo_digital_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "linea_negocio_id", nullable = false)
    private Long lineaNegocio;

    @Column(name = "tipo_tercero", length = 20)
    private String tipoTercero;

    @Column(name = "categoria_archivo_id", nullable = false)
    private Long categoriaArchivo;
    @Column(name = "archivo_digital", length = 100)
    private String nombreFile;
    @Column(length = 150)
    private String descripcion;
    @Column(name = "ruta_Archivo",length = 255)
    private String rutaArchivo;
    @Value("N")
    @Column(name = "visible_archivo", length = 2)
    private String visible;
    @Value("N")
    @Column(name = "requerido_cliente", length = 2)
    private String requeridoCliente;
    @Value("N")
    @Column(name = "requerido_fabrica",length = 2)
    private String requeridoFabrica;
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
    @Column(name = "descargable")
    private String descargable;
    @Column(name = "ruta_plantilla")
    private String rutaPlantilla;


}
