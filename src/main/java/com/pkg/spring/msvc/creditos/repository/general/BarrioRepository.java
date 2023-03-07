package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.Barrio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BarrioRepository extends JpaRepository<Barrio,Long> {
    Optional<List<Barrio>> findByCiudadId(String ciudadId);
}
