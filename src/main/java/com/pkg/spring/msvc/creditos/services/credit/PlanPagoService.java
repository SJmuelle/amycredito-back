package com.pkg.spring.msvc.creditos.services.credit;

import com.pkg.spring.msvc.creditos.dto.credit.DatosPlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.credit.PlanPagoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.repository.general.LineaNegocioRepository;
import com.pkg.spring.msvc.creditos.util.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PlanPagoService {

    private final LineaNegocioRepository lineaNegocioRepository;

    public PlanPagoService(LineaNegocioRepository lineaNegocioRepository) {
        this.lineaNegocioRepository = lineaNegocioRepository;
    }

    public ResponseEntity<RespuestasDto> simulador(DatosPlanPagoDto item){
        RespuestasDto response;
        List<PlanPagoDto> lista = new ArrayList<>();

        switch (item.getSimulacion()) {
            case "SC":
                var linea = lineaNegocioRepository.findById(item.getLineaNegocio());
                if(linea.isEmpty()){
                    response = RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg(Constants.Msg.NOT_FOUND_FORMAT)
                        .build();
                    return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
                }
                item.setTipoFormula(linea.get().getTipoFormula());
                lista = generarPlanPago(item);
                break;
            case "SF":
                lista = this.metodo1(item);
                break;
            default:
                return  ResponseEntity.ok( RespuestasDto.builder()
                                                    .validate(false)
                                                    .status(HttpStatus.NOT_FOUND.value())
                                                    .msg("tipo de simulacion no valido")
                                                    .build());

        }
        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(lista).build();
        return ResponseEntity.ok(response);
    }

    public List<PlanPagoDto> generarPlanPago(DatosPlanPagoDto item){
        List<PlanPagoDto> lista = new ArrayList<>();
        switch (item.getTipoFormula()){
            case "F1":
                lista = this.metodo1(item);
                break;
            case "F2":
                lista = this.metodo2(item);
                break;
            default:

                break;
        }
        return lista;
    }

    private List<PlanPagoDto> metodo1(DatosPlanPagoDto item){
        List<PlanPagoDto> lista = new ArrayList<>();

        Double valorInteres     = 0.0;
        Double saldoFinal       = 0.0;
        Double valorCuota       = 0.0;
        Double valorSeguro      = 0.0;
        Double cuotaManejo      = 0.0;
        Double seguro           = 0.0;
        Double tasaInteres      = item.getTasaInteres();
        Double capital          = item.getMonto()/item.getPlazo();
        Double saldoInicial     = item.getMonto();
        valorSeguro             = seguro/item.getPlazo();

        for(int i = 1; i <= item.getPlazo(); i++){
            valorInteres = saldoInicial * tasaInteres;
            saldoFinal = saldoInicial - capital;

            if (saldoFinal < 0){ saldoFinal = 0.0; }

            valorCuota = valorInteres + capital + cuotaManejo + seguro;

            var plan = PlanPagoDto.builder()
                                    .item(i)
                                    .saldoInicial(saldoInicial)
                                    .valorInteres(valorInteres)
                                    .saldoCapital(capital)
                                    .cuotaManejo(cuotaManejo)
                                    .valorSeguro(valorSeguro)
                                    .valorCuota(valorCuota)
                                    .saldoFinal(saldoFinal)
                                    .build();
            lista.add(plan);
            saldoInicial = saldoFinal;
        }
        return lista;
    }
    public List<PlanPagoDto> metodo2(DatosPlanPagoDto item){
        List<PlanPagoDto> lista = new ArrayList<>();

        Double valorInteres     = 0.0;
        Double saldoFinal       = 0.0;
        Double valorCuota       = 0.0;
        Double valorSeguro      = 0.0;
        Double cuotaManejo      = 0.0;
        Double seguro           = 0.0;
        Double tasaInteres      = item.getTasaInteres();
        Double capital          = item.getMonto() / item.getPlazo();
        Double saldoInicial     = item.getMonto();
        valorSeguro             = seguro/item.getPlazo();
        valorInteres            = saldoInicial * tasaInteres;

        for(int i = 1; i <= item.getPlazo(); i++){
            saldoFinal = saldoInicial - capital;
            if (saldoFinal<0){
                saldoFinal = 0.0;
            }
            valorCuota = valorInteres + capital + cuotaManejo + seguro;
            var plan = PlanPagoDto.builder()
                                    .item(i)
                                    .saldoInicial(saldoInicial)
                                    .valorInteres(valorInteres)
                                    .saldoCapital(capital)
                                    .cuotaManejo(cuotaManejo)
                                    .valorSeguro(valorSeguro)
                                    .valorCuota(valorCuota)
                                    .saldoFinal(saldoFinal)
                                    .build();
            lista.add(plan);
            saldoInicial = saldoFinal;
        }
        return lista;
    }

}
