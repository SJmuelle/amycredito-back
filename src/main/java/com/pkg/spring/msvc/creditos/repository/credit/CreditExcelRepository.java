package com.pkg.spring.msvc.creditos.repository.credit;

import com.pkg.spring.msvc.creditos.dto.credit.ICreditExcel;
import com.pkg.spring.msvc.creditos.dto.credit.ICreditExcelImpl;
import com.pkg.spring.msvc.creditos.entity.credit.CreditExcel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CreditExcelRepository extends JpaRepository<CreditExcel, Long> {

    @Query(value = """
              SELECT nro_credito as "numeroCredito", nombre_completo as "nombreCompleto",
                telefono, to_char(fecha,'DD/MM/YYYY') as fecha,
               extract(YEAR FROM age(cast(now() as DATE), cast(fecha as DATE))) * 12 + 
               extract(MONTH FROM age (cast(now() as DATE), cast(fecha as DATE))) as "tiempoTranscurido",
               tiempo_proyectado as "tiempoProyectado", valor_credito as "valorCredito",
               tasa_interes as "tasaInteres", valor_interes as "valorInteres",
               valor_cuota as "valorCuota",
               valor_abono as "valorAbono", valor_total as "valorTotal" ,
               valor_saldo as "valorSaldo", observacion
            FROM public.sol_creditos_excel
                        """, nativeQuery = true)
    List<ICreditExcel> obtenerCreditosExcel();
}
