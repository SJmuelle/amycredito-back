package com.pkg.spring.msvc.creditos.repository.finanza;

import com.pkg.spring.msvc.creditos.dto.finanza.IInfoCausacionCredito;
import com.pkg.spring.msvc.creditos.entity.finanza.InterfazIntegracion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InterfazIntegracionRepository extends JpaRepository<InterfazIntegracion,Long> {

    @Query(value = """
                SELECT  cuenta_contable as cuentaContable,
                		gc.documento,
                		gc.nombre_completo as nombreCompleto,
                		sc.nro_credito as nroCredito,
                		(SELECT descripcion
                		   FROM gen_generic gg
                		   WHERE codigo_tabla='TIPO-INTREGRACION'
                		   AND gg.codigo_opcion = fcc.tipo_proceso) AS tipoProceso,
                		fcc.valor_debito as valorDebito,
                		fcc.valor_credito as valorCredito
                  FROM fin_causacion_credito fcc
                 INNER JOIN sol_creditos sc ON sc.nro_credito = fcc.nro_credito
                 INNER JOIN gen_clientes gc ON gc.documento = sc.documento
                 WHERE fcc.tipo_proceso = :tipoProceso
                """, nativeQuery = true)
    List<IInfoCausacionCredito> getInfoIntegracion(String tipoProceso);
}
