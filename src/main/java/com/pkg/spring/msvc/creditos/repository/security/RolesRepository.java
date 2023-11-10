package com.pkg.spring.msvc.creditos.repository.security;

import com.pkg.spring.msvc.creditos.entity.security.Rol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolesRepository extends JpaRepository<Rol,Long> {
}
