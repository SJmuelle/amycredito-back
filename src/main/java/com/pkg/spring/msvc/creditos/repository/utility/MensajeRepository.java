package com.pkg.spring.msvc.creditos.repository.utility;

import com.pkg.spring.msvc.creditos.entity.utility.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MensajeRepository extends JpaRepository<Mensaje, Long> {

    @Query("SELECT T FROM Mensaje T WHERE T.numeroIntento > 0 AND T.estado= 'PENDIENTE' ")
    Optional<List<Mensaje>> findByMensaje();
}
