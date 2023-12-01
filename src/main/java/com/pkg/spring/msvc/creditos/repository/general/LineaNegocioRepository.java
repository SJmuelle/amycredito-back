package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.dto.credit.IInfoUnidadNegocio;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface LineaNegocioRepository extends JpaRepository<LineaNegocio, Long> {

    @Query(value = """
            SELECT linea_negocio_id AS unidadNegocioId,
            linea_negocio AS unidadNegocio
            FROM gen_linea_negocio
            WHERE linea_negocio_id = :lineaId
            """,nativeQuery = true)
    Optional<IInfoUnidadNegocio> obtenerInfoLineaNegocio(Long lineaId);
}
