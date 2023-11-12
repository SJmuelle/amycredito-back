package com.pkg.spring.msvc.creditos.repository.security;

import com.pkg.spring.msvc.creditos.dto.security.IStepStgAnt;
import com.pkg.spring.msvc.creditos.entity.general.StepCredito;
import com.pkg.spring.msvc.creditos.entity.security.Rol;
import com.pkg.spring.msvc.creditos.entity.security.RolStep;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolStepRepository extends JpaRepository<RolStep,Long> {
    @Query(value = """
            SELECT  urs.step_anterior_id as stepAnterior,
            urs.step_credito_id as stepActual,
            urs.step_sgt_id as stepSiguiente
            FROM usr_roles_steps urs
            INNER JOIN usr_roles_usuarios uru ON uru.rol_id = urs.rol_id
            WHERE urs.rol_id IN (1)
            AND uru.usuario_id = :nameUser
            AND urs.step_credito_id = :stepActual
            AND urs.estado= 'A'
            """, nativeQuery = true)
    Optional<IStepStgAnt> findByRolFlujoCompletoAndStepCreditoAndEstado(String nameUser, Long stepActual);
    @Query(value = """
            SELECT  urs.step_anterior_id as stepAnterior,
            urs.step_credito_id as stepActual,
            urs.step_sgt_id as stepSiguiente
            FROM usr_roles_steps urs
            INNER JOIN usr_roles_usuarios uru ON uru.rol_id = urs.rol_id
            WHERE urs.rol_id IN (2)
            AND uru.usuario_id = :nameUser
            AND urs.step_credito_id = :stepActual
            AND urs.estado= 'A'
            """, nativeQuery = true)
    Optional<IStepStgAnt> findByRolFlujoSinCodeudorAndStepCreditoAndEstado(String nameUser, Long stepActual);
}
