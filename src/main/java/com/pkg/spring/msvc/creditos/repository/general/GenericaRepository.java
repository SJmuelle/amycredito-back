package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.Generica;
import com.pkg.spring.msvc.creditos.entity.general.IdClass.GenericId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GenericaRepository extends JpaRepository<Generica, GenericId> {
    Optional<List<Generica>> findByTable(String table);
    Optional<Generica> findByTableAndCode(String table,String code);
}
