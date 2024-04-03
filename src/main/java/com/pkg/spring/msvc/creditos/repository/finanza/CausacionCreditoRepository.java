package com.pkg.spring.msvc.creditos.repository.finanza;

import com.pkg.spring.msvc.creditos.entity.finanza.CausacionCredito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CausacionCreditoRepository extends JpaRepository<CausacionCredito, Long> {
}
