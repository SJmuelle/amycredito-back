package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.RecursoApi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface RecursoApiRepository extends JpaRepository<RecursoApi,Long> {
    Optional<List<RecursoApi>> findByApiAndEntidad(String api, String entidad);
}
