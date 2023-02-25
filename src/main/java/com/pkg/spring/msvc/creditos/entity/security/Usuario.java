package com.pkg.spring.msvc.creditos.entity.security;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter @Setter

@Entity(name = "usr_usuario")
public class Usuario {
    @Id
    @Column(name = "identificacion",length = 30)
    private String identificacion;
    @Column(name = "nombre_completo",length = 150)
    private String nombre;
    @Column(name = "celular",length = 50)
    private String celular;
    @Column(name = "email",length = 60, unique = true)
    private String email;
    @Column(name = "password",length = 50)
    private String password;

    @Column(name = "user_name",length = 60, unique = true)
    private String userName;
    @Column(name = "tipo_usuario",length = 50)
    private String tipoUsuario;

    @Column(name = "avatar_usuario",length = 20)
    private String avatarUsuario;

    @Column(name = "access_token", length = 500)
    private String accessToken;

}
