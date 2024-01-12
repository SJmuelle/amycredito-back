package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.dto.credit.InfoDocumentosSolicitudDto;
import com.pkg.spring.msvc.creditos.entity.credit.ArchivoSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArchivoSolicitudRepository extends JpaRepository<ArchivoSolicitud,Long> {
    List<ArchivoSolicitud> findByNumeroCreditoAndEstadoReg(Long numeroCredito, String estadoReg);
    Optional<ArchivoSolicitud> findByNumeroCreditoAndIdAndEstadoReg(Long numeroCredito,Long id, String estadoReg);
    Optional<List<ArchivoSolicitud>> findByIdAndNumeroCreditoAndEstadoReg(Long id, Long numeroCredito, String estadoReg);
    Optional<List<ArchivoSolicitud>> findByArchivoDigitalAndNumeroCreditoAndEstadoReg(Long archivoDigital, Long numeroCredito, String estadoReg);
    Optional<ArchivoSolicitud> findByNumeroCreditoAndArchivoDigitalAndEstadoReg(Long numeroCredito, Long archivoDigital, String estadoReg);
    Optional<ArchivoSolicitud> findByIdAndNumeroCreditoAndArchivoDigitalAndEstadoReg(Long id, Long numeroCredito, Long archivoDigital, String estadoReg);

    @Query(value = "SELECT sac.nro_credito AS \"numeroSolicitud\", \n" +
            "       g.linea_negocio_id AS \"lineaNegocioId\",\n" +
            "       g.archivo_digital_id AS \"archivoDigitalId\",\n" +
            "       g.categoria_archivo_id AS \"cartegoriaDigitalId\",\n" +
            "       g.archivo_digital AS \"nombreArchivo\",\n" +
            "       g.requerido_cliente AS \"requeridoCliente\",\n" +
            "       g.requerido_fabrica AS \"requeridoFabrica\",\n" +
            "       CASE WHEN sac.nro_credito IS NULL THEN 'N' ELSE 'S'END AS \"archivoCargado\"\n" +
            " FROM  gen_archivo_digital g LEFT JOIN \n" +
            "    (SELECT * FROM sol_archivos_creditos s\n" +
            "       WHERE s.nro_credito = :creditoId\n" +
            "         and s.estado_registro ='A' ) sac ON sac.archivo_digital_id = g.archivo_digital_id AND g.linea_negocio_id = sac.linea_negocio_id\n" +
            "WHERE g.linea_negocio_id = :lineaId", nativeQuery = true)
    List<InfoDocumentosSolicitudDto> getDocumentoSolicitud(@Param("creditoId") Long nroCredito, @Param("lineaId") Long linea);

}
