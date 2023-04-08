package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud,Long> {

    Optional<List<Solicitud>> findByEstadoReg(String estadoReg);
    Optional<List<Solicitud>> findByIdentificacionAndEstadoReg(String identificacion, String estadoReg);
    Optional<List<Solicitud>> findByEstadoRegAndEstadoCredito(String estadoReg, String estadoCredito);
}
