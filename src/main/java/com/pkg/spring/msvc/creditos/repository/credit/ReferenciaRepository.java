package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.Referencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReferenciaRepository extends JpaRepository<Referencia,Long> {
    Optional<List<Referencia>> findByNumeroSolicitudAndEstado(Long numeroSolicitud, String estado);
    Optional<List<Referencia>> findByNumeroSolicitudAndTipoTerceroAndEstado(Long numeroSolicitud,
                                                                            String tipoTercero,
                                                                            String estado);
    Optional<Referencia> findByNumeroSolicitudAndIdRerefencia(Long numeroSolicitud, Long idRerefencia);
}
