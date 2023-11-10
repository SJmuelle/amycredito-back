package com.pkg.spring.msvc.creditos.entity.security;

import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter
@Entity(name = "usr_roles")
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_rol")
    private Long idRol;
    @Column(name = "nombre_rol",length = 150)
    private String nombreRol;
    @Column(name = "estado",length = 5)
    private String estado;
}
