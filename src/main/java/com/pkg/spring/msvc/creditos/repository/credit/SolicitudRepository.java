package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.dto.credit.IInfoBasicoCliente;
import com.pkg.spring.msvc.creditos.entity.credit.Solicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SolicitudRepository extends JpaRepository<Solicitud,Long> {

    Optional<List<Solicitud>> findByEstadoReg(String estadoReg);
    Optional<List<Solicitud>> findByIdentificacionAndEstadoReg(String identificacion, String estadoReg);
    Optional<List<Solicitud>> findByEstadoRegAndEstadoCredito(String estadoReg, String estadoCredito);

    @Query(value = """
            SELECT gc.nombre_completo AS nombreCompleto,
            gc.celular AS celular,
            gc.telefono AS telefono,gc.nombre_completo AS nombre_cliente
            FROM sol_creditos sc
            INNER JOIN gen_clientes gc ON gc.documento = sc.documento
            WHERE nro_credito = :nroCredito
            """,nativeQuery = true)
    Optional<IInfoBasicoCliente> obtenerInfoClientePorNroCredito(Long nroCredito);
}
