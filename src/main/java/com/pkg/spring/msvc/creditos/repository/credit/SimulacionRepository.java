package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.Simulacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SimulacionRepository extends JpaRepository<Simulacion,Long> {
}
