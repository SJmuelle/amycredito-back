package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.entity.credit.IdClass.TerceroId;
import com.pkg.spring.msvc.creditos.entity.credit.Tercero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TerceroRepository extends JpaRepository<Tercero, TerceroId> {
    @Query(value = "SELECT T FROM Tercero T WHERE T.tipo ='C' AND estadoReg ='A'" +
            " AND numerCredito = :numeroCredito ")
    Optional<List<Tercero>> findByCodedudor(Long numeroCredito);
}
