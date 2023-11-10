package com.pkg.spring.msvc.creditos.repository.security;

import com.pkg.spring.msvc.creditos.entity.security.Rol;
import com.pkg.spring.msvc.creditos.entity.security.RolUsuario;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesUsuarioRepository  extends JpaRepository<RolUsuario, Long> {
    Optional<RolUsuario> findByRolAndUsuario(Rol rol, Usuario usuario);

}
