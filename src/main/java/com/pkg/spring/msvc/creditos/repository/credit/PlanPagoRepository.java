package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.PlanPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PlanPagoRepository extends JpaRepository<PlanPago,Long> {

    Optional<List<PlanPago>> findByNumeroCreditoAndEstadoReg(Long numeroCredito,
                                                             String estadoReg);

    Optional<List<PlanPago>> findByPlanPagoIdAndEstadoReg(Long planPagoId,
                                                             String estadoReg);
    Optional<PlanPago> findByPlanPagoIdAndNumeroCreditoAndItemAndEstadoReg(Long planPagoId,
                                                                                Long numeroCredito,
                                                                                int item,
                                                                                String estadoReg);
}
