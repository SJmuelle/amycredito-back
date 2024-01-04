package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.TasaEfectivaAnual;
import com.pkg.spring.msvc.creditos.entity.general.TipoFormula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TasaEfectivaAnualRepository extends JpaRepository<TasaEfectivaAnual,Long> {

    Optional<TasaEfectivaAnual> findByPeriodoAndTipoFormula(String periodo, TipoFormula tipoFormula);
    Optional<List<TasaEfectivaAnual>> findByTipoFormula(TipoFormula tipoFormula);

}
