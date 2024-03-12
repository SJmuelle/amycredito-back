package com.pkg.spring.msvc.creditos.services.credit;

import com.pkg.spring.msvc.creditos.dto.credit.InfoMoras;
import com.pkg.spring.msvc.creditos.dto.credit.WompiCuotaDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.interfaces.credit.WompiInterfaz;
import com.pkg.spring.msvc.creditos.repository.credit.DetallePlanPagoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WompiService implements WompiInterfaz {
    private final DetallePlanPagoRepository detallePlanPagoRepository;

    @Override
    public ResponseEntity<RespuestasDto> getCuotaPorPagar(String documento) {
        Optional<InfoMoras> cuotaValor = detallePlanPagoRepository.findByInfoValorPorPagar(documento);

        if(cuotaValor.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());
        }

        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(WompiCuotaDto.builder()
                        .nombreCompleto(cuotaValor.get().getNombreCompleto())
                        .cuotaMes(cuotaValor.get().getValorMora())
                        .diasMora(cuotaValor.get().getDiasMora())
                        .totalCredito(cuotaValor.get().getTotalCredito())
                        .cantCuotasTotales(cuotaValor.get().getCantCuotasTotales())
                        .cantCuotasPagadas(cuotaValor.get().getCantCuotasPagadas())
                        .build()).build();
        return ResponseEntity.ok(response);
    }
}
