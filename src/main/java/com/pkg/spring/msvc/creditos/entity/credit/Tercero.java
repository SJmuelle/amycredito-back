package com.pkg.spring.msvc.creditos.entity.credit;

import com.pkg.spring.msvc.creditos.entity.credit.IdClass.TerceroId;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.hibernate.annotations.RowId;

import java.time.LocalDateTime;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder

@Entity
@Table(name = "sol_tercero") //, schema = "credit")
@IdClass(TerceroId.class)
public class Tercero {

    @Id
    @Column(name = "nro_credito")
    private Long numerCredito;

    @Id
    @Column(name = "documento", length = 20)
    private String identificacion;

    @Id
    @Column(name = "tipo", length = 5)
    private String tipo;

    @Column(name = "correo_contacto", length = 50)
    private String correoContacto;

    @Column(name = "celular_contacto", length = 50)
    private String celularContacto;

    @Column(name = "telefono_contacto", length = 50)
    private String telefonoContacto;

    @Column(name = "departamento_contacto_id", length = 20)
    private String dptoContacto;

    @Column(name = "ciudad_contacto_id", length = 20)
    private String ciudadContacto;

    @Column(name = "barrio_contacto_id")
    private long barrioContacto;

    @Column(name = "direccion_contacto")
    private String direccionContacto;

    @Column(name = "actividad_economica_id", length = 10)
    private String actividadEconomica;

    @Column(name = "empresa", length = 100)
    private String empresa;

    @Column(name = "tipo_contrato_id", length = 10)
    private String tipoContrato;

    @Column(name = "cargo", length = 50)
    private String cargo;

    @Column(name = "salario")
    private Double salario = Double.valueOf(0);

    @Column(name = "valor_pension")
    private Double valorPension = Double.valueOf(0);

    @Column(name = "motivo_pesion", length = 250)
    private String motivoPension;

    @Column(name = "descripcion_actividad_economica", length = 150)
    private String descripcionActividadEconomica;

    @Column(name = "valor_actividad")
    private Double valorActividad = Double.valueOf(0);

    @Column(name = "tipo_desembolso", length = 10)
    private String tipoDesembolso;

    @Column(name = "tipo_cuenta", length = 10)
    private String tipoCuenta;

    @Column(name = "entidad_bancaria_id", length = 30)
    private Long entidadBancariaId;

    @Column(name = "numero_cuenta", length = 30)
    private String numeroCuenta;

    @Column(name = "billetera_movil", length = 30)
    private String billeteraMovil;

    @Column(name = "tipo_cuota", length = 10)
    private String tipoCuota;

    @Column(name = "tarjeta_embargada", length = 5)
    private String tarjetaEmbargada;

    @Column(name = "clave_tarjeta", length = 15)
    private String claveTarjeta;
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
