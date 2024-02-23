package com.pkg.spring.msvc.creditos.services.finanza;

import com.pkg.spring.msvc.creditos.dto.finanza.DatosDetallePagosCuotaDto;
import com.pkg.spring.msvc.creditos.dto.finanza.DatosPagoCuotaDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.credit.DetallePlanPago;
import com.pkg.spring.msvc.creditos.entity.credit.Solicitud;
import com.pkg.spring.msvc.creditos.entity.finanza.DetalleEgreso;
import com.pkg.spring.msvc.creditos.entity.finanza.Egreso;
import com.pkg.spring.msvc.creditos.interfaces.finanza.PagosCuotasInterfaz;
import com.pkg.spring.msvc.creditos.repository.credit.DetallePlanPagoRepository;
import com.pkg.spring.msvc.creditos.repository.credit.SolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.finanza.DetalleEgresoRepository;
import com.pkg.spring.msvc.creditos.repository.finanza.EgresoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class PagosCuotasService implements PagosCuotasInterfaz {
    private final EgresoRepository egresoRepository;
    private final DetalleEgresoRepository detalleEgresoRepository;
    private final SolicitudRepository solicitudRepository;
    private final DetallePlanPagoRepository detallePlanPagoRepository;

    public PagosCuotasService(EgresoRepository egresoRepository, DetalleEgresoRepository detalleEgresoRepository, SolicitudRepository solicitudRepository,
                              DetallePlanPagoRepository planPagoRepository) {
        this.egresoRepository = egresoRepository;
        this.detalleEgresoRepository = detalleEgresoRepository;
        this.solicitudRepository = solicitudRepository;
        this.detallePlanPagoRepository = planPagoRepository;
    }


    @Transactional
    @Override
    public ResponseEntity<RespuestasDto> generarPago(DatosPagoCuotaDto item, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = solicitudRepository.findById(item.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();

        List<DetallePlanPago> listCuotas = detallePlanPagoRepository.findByNumeroCreditoAndPlanPagoIdAndEstadoRegOrderByItemAsc(
                item.getNumeroSolicitud(),
                item.getNumeroPlanPago(),
                Constants.EstadoReg.REG_ACTIVO);
        if (listCuotas.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND + " realacionada al numero de item plan de pago")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Double valorTotalPago =item.getValorTotalPago();

        Egreso egresoDB = new Egreso();
        egresoDB.setNumeroCredito(solicitudDB.getNumeroCredito());
        egresoDB.setIdentificacion(solicitudDB.getIdentificacion());
        egresoDB.setValorEgreso(item.getValorTotalPago());
        egresoDB.setUsuarioCreacion(user.getId());
        egresoDB = egresoRepository.save(egresoDB);

        for (Integer index = 0; index < listCuotas.size(); index++) {

            DetallePlanPago detallePlanPagoDB = listCuotas.get(index);
            Double saldo = detallePlanPagoDB.getValorSaldoCuota() - valorTotalPago;
            Double valorSaldoCuota = 0.0;
            Double valorAbonoCuota = 0.0;
            if (saldo > 0) {
                valorAbonoCuota = valorTotalPago;
                valorSaldoCuota = saldo;
                detallePlanPagoDB.setEstadoCuota(Constants.EstadoCuota.PAGO_PARCIAL);
            } else {
                valorAbonoCuota = detallePlanPagoDB.getValorSaldoCuota() ;
                valorSaldoCuota= 0.0;
                detallePlanPagoDB.setEstadoCuota(Constants.EstadoCuota.PAGO_TOTAL);
            }
            detallePlanPagoDB.setValorAbonoCuota(valorAbonoCuota);
            detallePlanPagoDB.setValorSaldoCuota(valorSaldoCuota);
            detallePlanPagoDB.setFechaPagoCuota(new Date());

            detallePlanPagoRepository.save(detallePlanPagoDB);

            DetalleEgreso detalleDB = new DetalleEgreso();
            detalleDB.setItem(index + 1);
            detalleDB.setNumeroEgreso(egresoDB.getNumeroEgreso());
            detalleDB.setIdentificacion(egresoDB.getIdentificacion());
            detalleDB.setTipo(Constants.TipoEgreso.PLAN_PAGO);
            detalleDB.setReferencia(String.valueOf(detallePlanPagoDB.getDetallePlanPagoId()));
            detalleDB.setValorDetalleEgreso(valorAbonoCuota);
            detalleDB.setUsuarioCreacion(user.getId());
            detalleEgresoRepository.save(detalleDB);
            valorTotalPago -= valorAbonoCuota;
            if(valorTotalPago <= 0){
                break;
            }
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(egresoDB).build();
        return ResponseEntity.ok(response);
    }
}

