package com.pkg.spring.msvc.creditos.repository.finanza;

import com.pkg.spring.msvc.creditos.entity.finanza.Egreso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EgresoRepository extends JpaRepository<Egreso,Long> {
}
