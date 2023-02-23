package com.pkg.spring.msvc.creditos.repository.security;

import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, String> {
    Optional<Usuario> findByUserNameAndPassword(String userName, String password);
    Optional<Usuario> findByUserNameOrEmail(String userName, String email);
}
