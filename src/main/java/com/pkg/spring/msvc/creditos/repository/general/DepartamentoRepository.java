package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.Departamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartamentoRepository extends JpaRepository<Departamento, String> {

}
