package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.DetallePlanPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetallePlanPagoRepository extends JpaRepository<DetallePlanPago,Long> {

    Optional<List<DetallePlanPago>> findByNumeroCreditoAndEstadoReg(Long numeroCredito,
                                                                    String estadoReg);

    Optional<List<DetallePlanPago>> findByPlanPagoIdAndEstadoReg(Long planPagoId,
                                                                 String estadoReg);
    Optional<DetallePlanPago> findByNumeroCreditoAndItemAndEstadoReg(Long numeroCredito,
                                                                     int item,
                                                                     String estadoReg);
}
