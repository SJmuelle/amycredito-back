package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.dto.credit.InfoMoras;
import com.pkg.spring.msvc.creditos.entity.credit.DetallePlanPago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DetallePlanPagoRepository extends JpaRepository<DetallePlanPago, Long> {

    Optional<List<DetallePlanPago>> findByNumeroCreditoAndEstadoReg(Long numeroCredito,
                                                                    String estadoReg);

    Optional<List<DetallePlanPago>> findByPlanPagoIdAndEstadoReg(Long planPagoId,
                                                                 String estadoReg);

    Optional<DetallePlanPago> findByNumeroCreditoAndItemAndEstadoReg(Long numeroCredito,
                                                                     Long item,
                                                                     String estadoReg);

    Optional<DetallePlanPago> findByNumeroCreditoAndPlanPagoIdAndDetallePlanPagoIdAndEstadoReg(Long numeroCredito,
                                                                                               Long planPagoId,
                                                                                               Long detallePlanPagoId,
                                                                                               String estadoReg);

    List<DetallePlanPago> findByNumeroCreditoAndPlanPagoIdAndEstadoRegOrderByItemAsc(Long numeroCredito,
                                                                                     Long planPagoId,
                                                                                     String estadoReg);

    @Query(value = """
            SELECT  detalle_plan_pago_id, cuota_manejo, estado_cuota, 
                    estado_registro,fecha_actualizacion, fecha_creacion, 
                    fecha_pago, fecha_pago_cuota,nro_plan_pago, linea_negocio_id, 
                    nro_credito, saldo_capital,saldo_final, saldo_inicial, 
                    usuario_actualizacion, usuario_creacion,valor_abono_cuota,
                    valor_cuota, valor_interes, valor_saldo_cuota, 
                    valor_seguro, plan_pago_id, DIAS_MORA
              FROM SOL_DETALLE_PLAN_PAGOS  
             WHERE NRO_CREDITO = :idNumeroCredito 
               AND ESTADO_REGISTRO ='A'  
               AND ESTADO_CUOTA != 'PT'
               AND VALOR_SALDO_CUOTA > 0 
               ORDER BY detalle_plan_pago_id """, nativeQuery = true)
    Optional<List<DetallePlanPago>> findByDetallePlandePago(Long idNumeroCredito);

    @Query(value = """
            SELECT  detalle_plan_pago_id, cuota_manejo, estado_cuota,
                    estado_registro,fecha_actualizacion, fecha_creacion,
                    fecha_pago, fecha_pago_cuota,nro_plan_pago, linea_negocio_id,
                    nro_credito, saldo_capital,saldo_final, saldo_inicial,
                    usuario_actualizacion, usuario_creacion,valor_abono_cuota,
                    valor_cuota, valor_interes, valor_saldo_cuota,
                    valor_seguro, plan_pago_id, DIAS_MORA
              FROM SOL_DETALLE_PLAN_PAGOS
             WHERE PLAN_PAGO_ID = :idNumero
               AND ESTADO_REGISTRO ='A'     
               AND ESTADO_CUOTA != 'PT'
               AND VALOR_SALDO_CUOTA > 0 
               ORDER BY detalle_plan_pago_id """, nativeQuery = true)
    Optional<List<DetallePlanPago>> findByDetallePlandePagoId(Long idNumero);

    @Query(value = """
            SELECT  detalle_plan_pago_id, cuota_manejo, estado_cuota,
                           sdpp.estado_registro,sdpp.fecha_actualizacion, sdpp.fecha_creacion,
                           fecha_pago, fecha_pago_cuota,nro_plan_pago, linea_negocio_id,
                           sdpp.nro_credito, saldo_capital,saldo_final, saldo_inicial,
                           sdpp.usuario_actualizacion, sdpp.usuario_creacion,valor_abono_cuota,
                           sdpp,sdpp.valor_cuota, valor_interes, valor_saldo_cuota,
                           valor_seguro, plan_pago_id, DIAS_MORA
                     FROM SOL_DETALLE_PLAN_PAGOS sdpp
                    INNER JOIN sol_creditos sc ON sc.nro_credito = sdpp.nro_credito
                    WHERE sdpp.ESTADO_REGISTRO ='A'
                      AND ESTADO_CUOTA != 'PT'
                      AND VALOR_SALDO_CUOTA > 0
                      AND sc.documento = :documento
                      ORDER BY plan_pago_id, detalle_plan_pago_id
                      """, nativeQuery = true)
    Optional<List<DetallePlanPago>> findByDetallePlandepagoDocumento(String documento);

    @Query(value = """ 
            SELECT DETALLE_PLAN_PAGO_ID, CUOTA_MANEJO, ESTADO_CUOTA,
            	   ESTADO_REGISTRO,FECHA_ACTUALIZACION, FECHA_CREACION,
            	   FECHA_PAGO, FECHA_PAGO_CUOTA,NRO_PLAN_PAGO, LINEA_NEGOCIO_ID,
            	   NRO_CREDITO, SALDO_CAPITAL,SALDO_FINAL, SALDO_INICIAL,
            	   USUARIO_ACTUALIZACION, USUARIO_CREACION,VALOR_ABONO_CUOTA,
            	   VALOR_CUOTA, VALOR_INTERES, VALOR_SALDO_CUOTA,
            	   VALOR_SEGURO, PLAN_PAGO_ID, DIAS_MORA
              FROM SOL_DETALLE_PLAN_PAGOS 
             WHERE ESTADO_REGISTRO ='A'
               AND ESTADO_CUOTA  NOT IN ('PT')
               AND VALOR_SALDO_CUOTA > 0
               AND DATE(FECHA_PAGO)  < Date(NOW() + interval '2 month') 
               ORDER BY detalle_plan_pago_id """, nativeQuery = true)
    Optional<List<DetallePlanPago>> findByCoutaApagar();

    @Query(value = """ 
            SELECT DETALLE_PLAN_PAGO_ID, CUOTA_MANEJO, ESTADO_CUOTA,
            	   ESTADO_REGISTRO,FECHA_ACTUALIZACION, FECHA_CREACION,
            	   FECHA_PAGO, FECHA_PAGO_CUOTA,NRO_PLAN_PAGO, LINEA_NEGOCIO_ID,
            	   NRO_CREDITO, SALDO_CAPITAL,SALDO_FINAL, SALDO_INICIAL,
            	   USUARIO_ACTUALIZACION, USUARIO_CREACION,VALOR_ABONO_CUOTA,
            	   VALOR_CUOTA, VALOR_INTERES, VALOR_SALDO_CUOTA,
            	   VALOR_SEGURO, PLAN_PAGO_ID, DIAS_MORA
              FROM SOL_DETALLE_PLAN_PAGOS 
             WHERE ESTADO_REGISTRO ='A'
               AND ESTADO_CUOTA  NOT IN ('PT')
               AND VALOR_SALDO_CUOTA > 0
               AND DATE(FECHA_PAGO)  < Date(NOW()) 
               ORDER BY detalle_plan_pago_id """, nativeQuery = true)
    Optional<List<DetallePlanPago>> findByCoutaMora();

    @Query(value = """
            SELECT  detalle_plan_pago_id, cuota_manejo, estado_cuota,
                    estado_registro,fecha_actualizacion, fecha_creacion, 
                    fecha_pago, fecha_pago_cuota,nro_plan_pago, linea_negocio_id, 
                    nro_credito, saldo_capital,saldo_final, saldo_inicial, 
                    usuario_actualizacion, usuario_creacion,valor_abono_cuota,
                    valor_cuota, valor_interes, valor_saldo_cuota, 
                    valor_seguro, plan_pago_id, DIAS_MORA
              FROM SOL_DETALLE_PLAN_PAGOS  
             WHERE NRO_CREDITO = :idNumeroCredito 
               AND ESTADO_REGISTRO ='A'  
               AND ESTADO_CUOTA != 'PP' 
               ORDER BY detalle_plan_pago_id """, nativeQuery = true)
    Optional<List<DetallePlanPago>> findByCuotasPagadas(Long idNumeroCredito);

    @Query(value = """
              SELECT  sc.nro_credito AS nroCredito, gc.nombre_completo AS nombreCompleto,
                   gc.correo_electronico AS correoElectronico,
                   SUM(valor_saldo_cuota) AS valorMora,  SUM(DIAS_MORA) AS diasMora
             FROM sol_detalle_plan_pagos sdpp  INNER JOIN sol_creditos sc ON sc.nro_credito = sdpp.nro_credito
             INNER JOIN gen_clientes gc ON gc.documento = sc.documento
            WHERE sdpp.ESTADO_REGISTRO ='A'
              AND ESTADO_CUOTA = 'MO'
              AND VALOR_SALDO_CUOTA > 0
              GROUP BY  sc.nro_credito, gc.nombre_completo, gc.correo_electronico
                                                  """, nativeQuery = true)
    List<InfoMoras> findByInfoCorreoMora();
    @Query(value = """
            SELECT  sc.nro_credito AS nroCredito, gc.documento, gc.nombre_completo AS nombreCompleto,
                                gc.correo_electronico AS correoElectronico,
                                round(SUM(valor_saldo_cuota)) AS valorMora,  SUM(DIAS_MORA) AS diasMora,
                                sc.monto_aprobado AS totalCredito,
                                COALESCE((SELECT count(1)  FROM sol_detalle_plan_pagos cp
                                 WHERE cp.ESTADO_REGISTRO ='A'
                                  AND cp.ESTADO_CUOTA = 'PT'
                                  AND cp.nro_credito= sc.nro_credito),0) AS cantCuotasPagadas,
                                sc.plazo AS cantCuotasTotales
                         FROM sol_detalle_plan_pagos sdpp  INNER JOIN sol_creditos sc ON sc.nro_credito = sdpp.nro_credito
                        INNER JOIN gen_clientes gc ON gc.documento = sc.documento
                        WHERE sdpp.ESTADO_REGISTRO ='A'
                          AND sc.documento = :documento
                          AND VALOR_SALDO_CUOTA > 0
                          AND DATE(sdpp.FECHA_PAGO)  < Date(NOW())
                        GROUP BY  sc.nro_credito, gc.nombre_completo, gc.documento, gc.correo_electronico
                                                  """, nativeQuery = true)
    Optional<InfoMoras> findByInfoValorPorPagar(String documento);

    @Query(value = """
            SELECT  sdpp.detalle_plan_pago_id
                FROM sol_detalle_plan_pagos sdpp  INNER JOIN sol_creditos sc ON sc.nro_credito = sdpp.nro_credito
                INNER JOIN gen_clientes gc ON gc.documento = sc.documento
                WHERE sdpp.ESTADO_REGISTRO ='A'
                AND sc.documento = :documento
                AND VALOR_SALDO_CUOTA > 0
                AND DATE(sdpp.FECHA_PAGO)  < Date(NOW())
                                                  """, nativeQuery = true)
    List<Long> findByInfoValorPorPagarIdDetalle(String documento);
}
