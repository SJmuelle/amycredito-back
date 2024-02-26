package com.pkg.spring.msvc.creditos.services.credit;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPagoCuotaDto;
import com.pkg.spring.msvc.creditos.dto.credit.InfoMoras;
import com.pkg.spring.msvc.creditos.dto.credit.WompiCuotaDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.credit.DetallePlanPago;
import com.pkg.spring.msvc.creditos.interfaces.credit.WompiInterfaz;
import com.pkg.spring.msvc.creditos.repository.credit.DetallePlanPagoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WompiService implements WompiInterfaz {
    private final DetallePlanPagoRepository detallePlanPagoRepository;

    @Override
    public ResponseEntity<RespuestasDto> getCuotaPorPagar(String documento) {
        Optional<List<DetallePlanPago>> planPago = detallePlanPagoRepository.findByDetallePlandepagoDocumento(documento);
        Optional<InfoMoras> cuotaValor = detallePlanPagoRepository.findByInfoValorPorPagar(documento);
        List<Long> detalles;
        if (cuotaValor.isPresent()) {
           detalles = detallePlanPagoRepository.findByInfoValorPorPagarIdDetalle(documento);
        } else {
            detalles = List.of();
        }

        if(planPago.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());
        }

        List<DatosPagoCuotaDto> listaCuotas = new ArrayList<>();
        for (DetallePlanPago e : planPago.get()) {
            boolean info = false;
            if (cuotaValor.isPresent() && detalles.isEmpty()) {
                info = detalles.contains(e.getDetallePlanPagoId());
            }
            listaCuotas.add(DatosPagoCuotaDto.builder()
                    .planPagoId(e.getPlanPagoId())
                    .detallePlanPagoId(e.getDetallePlanPagoId())
                    .itemPlanPago(e.getItem())
                    .FechaPago(e.getFechaDePago())
                    .numeroSolicitud(e.getNumeroCredito())
                    .lineaNegocio(e.getLineaNegocio())
                    .valorCuota(e.getValorCuota())
                    .valorAbonoCuota(e.getValorAbonoCuota())
                    .valorSaldoCuota(e.getValorSaldoCuota())
                    .infoPago(info)
                    .build());
        }

        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(WompiCuotaDto.builder()
                        .infoPago(cuotaValor.orElse(null))
                        .cuotasInfoPago(detalles)
                        .cuotasPlanPago(listaCuotas).build()).build();
        return ResponseEntity.ok(response);
    }
}
