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
            SELECT
            pa.pagare_id AS numeroPagare,
            COALESCE(ct.nombre, '')||' - ' ||TO_CHAR(NOW(),'YYYY-MM-DD') AS ciudadFecha,
            sc.line_negocio_id AS lineaNegocio,
            sc.nro_credito as numeroCredito,
            gc.nombre_completo AS nombreTitular,
            st.documento AS identificacionTitular,
            gc.tipo_documento AS tipoIdentificacionTitular,
            TO_CHAR(gc.fecha_expedicion,'YYYY-MM-DD') AS expedicionTitular,
            COALESCE(gc.direccion_residencia,'') AS direccionTitular,
            COALESCE(gc.celular,'')  AS celularTitular,
            COALESCE((SELECT gg.descripcion
            			FROM gen_generic gg
            		   WHERE gg.codigo_tabla='TIPO-TERCERO'
            		     AND gg.codigo_opcion= st.tipo),'')	 AS calidadFirmaTitular,
            '' AS representanteApoderadoTitular,
            COALESCE(ge.nombre_completo,'') AS nombreCodeudor,
            COALESCE(co.documento,'') AS identificacionCodeudor,
            COALESCE(ge.tipo_documento,'') AS tipoIdentificacionCodeudor,
            COALESCE(TO_CHAR(ge.fecha_expedicion,'YYYY-MM-DD'),'') AS expedicionCodeudor,
            COALESCE((SELECT gg.descripcion
            			FROM gen_generic gg
            		   WHERE gg.codigo_tabla='TIPO-TERCERO'
            		     AND gg.codigo_opcion= co.tipo),'')	 AS calidadFirmaCodeudor,
            '' AS representanteApoderadoCodeudor,
            'X' AS x,
            COALESCE(ct.nombre, '') AS ciudadFirma,
            TO_CHAR(NOW(),'YYYY')  AS annoFirma,
            TO_CHAR(NOW(),'MM') AS MesFirma,
            TO_CHAR(NOW(),'DD') AS DiasFirma,
            COALESCE(gc.correo_electronico, '') AS correoElectronico
            FROM sol_creditos sc
            INNER JOIN sol_tercero st ON st.nro_credito = sc.nro_credito
            AND st.documento = st.documento AND st.tipo ='T'
            INNER JOIN gen_clientes gc ON gc.documento = st.documento
            LEFT JOIN gen_ciudades ct ON ct.ciudad_id = st.ciudad_contacto_id
            LEFT JOIN sol_tercero co ON co.nro_credito = sc.nro_credito AND co.tipo ='C'
            LEFT JOIN gen_clientes ge ON ge.documento = co.documento
            LEFT JOIN sol_pagares pa ON pa.pagare_id = sc.numero_pagare
            AND pa.nro_credito = st.nro_credito
            WHERE sc.nro_credito = :nroCredito
            """,nativeQuery = true)
    Optional<IInfoBasicoCliente> obtenerInfoClientePorNroCredito(Long nroCredito);
}
