package com.pkg.spring.msvc.creditos.entity.general;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.sql.Date;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "gen_clientes")//, schema = "credit")
public class Cliente {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Id
    @Column(name = "documento", unique = true,length = 20)
    private String identificacion;
    @NotNull
    @Column(name = "tipo_documento", length = 6)
    private String tipoDocumento = "CC";
    @NotNull
    @Column(name = "nombre_completo", length = 150)
    private String nombreCompleto = this.primerNombre +" "+ this.primerApellido;
    @Column(name = "primer_nombre", length = 50)
    private String primerNombre;
    @Column(name = "segundo_nombre", length = 50)
    private String segundoNombre;
    @Column(name = "primer_apellido", length = 50)
    private String primerApellido;
    @Column(name = "segundo_apellido", length = 50)
    private String segundoApellido;
    @Column(name = "fecha_expedicion")
    private Timestamp fechaExpedicion;
    @Column(name = "departamento_expedicion_id", length = 20)
    private String departamentoExpedicion;
    @Column(name = "ciudad_expedicion_id", length = 20)
    private String ciudadExpedicion;
    @Column(name = "fecha_nacimiento")
    private Timestamp fechaNacimiento;
    @Column(name = "departamento_nacimiento_id", length = 20)
    private String departamentoNacimiento;
    @Column(name = "ciudad_nacimiento_id", length = 20)
    private String ciudadNacimiento;
    @Column(name = "correo_electronico", length = 70)
    private String email;
    @Column(name = "celular", length = 30)
    private String celular;
    @Column(name = "telefono", length = 30)
    private String telefono;
    @Column(name = "departamento_residencia_id", length = 20)
    private String departamentoResidencia;
    @Column(name = "ciudad_residencia_id", length = 20)
    private String ciudadResidencia;
    @Column(name = "barrio_residencia_id", length = 20)
    private String barrioResidencia;
    @Column(name = "tipo_nomenclatura", length = 20)
    private String tipoNomenclatura;
    @Column(name = "numero_via", length = 20)
    private String numeroVia;
    @Column(name = "nomenclatura", length = 30)
    private String nomenclatura;
    @Column(name = "complemento_direccion", length = 100)
    private String complementoDireccion;
    @Column(name = "direccion_residencia", length = 200)
    private String direccionResidencia;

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
