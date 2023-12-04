package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.dto.security.IStepStgAnt;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import com.pkg.spring.msvc.creditos.entity.general.StepLineaNegocio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StepLineaNegocioRepository extends JpaRepository<StepLineaNegocio,Long> {
    @Query(value = """
            SELECT  urs.step_anterior_id as stepAnterior,
            urs.step_credito_id as stepActual,
            urs.step_sgt_id as stepSiguiente
            FROM gen_steps_linea_negocio urs
            WHERE urs.linea_negocio_id = :lineaId
            AND urs.step_credito_id = :stepActual
            AND urs.estado= 'A'
            """, nativeQuery = true)
    Optional<IStepStgAnt> findByRolFlujoCompletoAndStepCreditoAndEstado(Long lineaId, Long stepActual);

    Optional<List<StepLineaNegocio>> findByLineaNegocio(LineaNegocio lineaNegocio);

}
