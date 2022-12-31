package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud,Long> {
}
