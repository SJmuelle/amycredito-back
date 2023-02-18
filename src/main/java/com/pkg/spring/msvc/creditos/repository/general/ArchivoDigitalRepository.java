package com.pkg.spring.msvc.creditos.repository.general;

import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArchivoDigitalRepository extends JpaRepository<ArchivoDigital,Long> {

    List<ArchivoDigital> findByLineaNegocio(Long lineaNegocio);

}
