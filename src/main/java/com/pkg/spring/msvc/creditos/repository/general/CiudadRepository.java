package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.Ciudad;
import com.pkg.spring.msvc.creditos.entity.general.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CiudadRepository extends JpaRepository<Ciudad, String> {
    Optional<List<Ciudad>> findByDepartamento(Departamento departamento);
}
