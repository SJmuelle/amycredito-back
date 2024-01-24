package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.general.TasaEfectivaAnualDto;
import com.pkg.spring.msvc.creditos.dto.general.TasaEfectivaAnualUpdateDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.TasaEfectivaAnual;
import com.pkg.spring.msvc.creditos.entity.general.TipoFormula;
import com.pkg.spring.msvc.creditos.interfaces.general.TasaEfectivaAnualInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.TasaEfectivaAnualRepository;
import com.pkg.spring.msvc.creditos.repository.general.TipoFormulaRepository;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.time.LocalDateTime;

import static com.pkg.spring.msvc.creditos.util.general.Common.redondear4Decimales;

@Service
public class TasaEfectivaAnualService implements TasaEfectivaAnualInterfaz {
    private final TasaEfectivaAnualRepository repository;
    private final TipoFormulaRepository tipoFormulaRepository;

    public TasaEfectivaAnualService(TasaEfectivaAnualRepository repository, TipoFormulaRepository tipoFormulaRepository) {
        this.repository = repository;
        this.tipoFormulaRepository = tipoFormulaRepository;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAll() {
        RespuestasDto response;
        var optional = repository.findAll();
        if (optional.size()==0){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }
        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(optional)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getById(Long id) {
        RespuestasDto response;
        var optional = repository.findById(id);
        if(optional.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(optional.get())
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getByTipoFormula(String tipo) {
        RespuestasDto response;
        var opTipo = tipoFormulaRepository.findById(tipo);
        if(opTipo.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted(" del tipo formula."))
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }
        TipoFormula tipoFormula = opTipo.get();
        var optional = repository.findByTipoFormula(tipoFormula);
        if(optional.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(optional.get())
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> save(TasaEfectivaAnualDto item, JwtUsuario user) {
        RespuestasDto response;
        TipoFormula tipoFormula = new TipoFormula();
        tipoFormula.setTipoFormulaId(item.getTipoFormula());

        var optional = repository.findByPeriodoAndTipoFormula(item.getPeriodo(),tipoFormula);
        if (optional.isPresent()){
            response  =  RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.CONFLICT.value())
                    .msg(Constants.Msg.CONFLICT)
                    .build();
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        var opTipo = tipoFormulaRepository.findById(item.getTipoFormula());
        if(opTipo.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.NOT_FOUND.value())
                            .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted(" del tipo formula"))
                            .build());
        }
        TasaEfectivaAnual tasaEfectivaAnual = new TasaEfectivaAnual();
        tasaEfectivaAnual.setPeriodo(item.getPeriodo());
        tasaEfectivaAnual.setAnno(item.getAnno());
        tasaEfectivaAnual.setMes(item.getMes());
        tasaEfectivaAnual.setTipoFormula(tipoFormula);
        tasaEfectivaAnual.setTasaEfectivaAnual(item.getTasaEfectivaAnual());
        double tasaMensual = Common.valorTasaMensual(item.getTasaEfectivaAnual());
        tasaEfectivaAnual.setTasaInteres(redondear4Decimales(tasaMensual));
        tasaEfectivaAnual.setTasaPorcentaje(redondear4Decimales(tasaMensual/100));
        tasaEfectivaAnual.setUsuarioCreacion(user.getId());
        tasaEfectivaAnual.setFechaCreacion(LocalDateTime.now());
/*
        opTipo.get().setTasaInteres(item.getTasaInteres());
        opTipo.get().setPorcentajeInteres(item.getTasaPorcentaje());
        tipoFormulaRepository.save(opTipo.get());
            */
        response  =  RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(tasaEfectivaAnual))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> update(TasaEfectivaAnualUpdateDto item, Long id, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(id);

        if(optional.isPresent()){
            var opTipo = tipoFormulaRepository.findById(optional.get().getTipoFormula().getTipoFormulaId());
            if(opTipo.isEmpty()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted(" del tipo formula"))
                        .build());
            }
            TasaEfectivaAnual tasaEfectivaAnual = optional.get();
            tasaEfectivaAnual.setTasaEfectivaAnual(item.getTasaEfectivaAnual());
            double tasaMensual = Common.valorTasaMensual(item.getTasaEfectivaAnual());
            tasaEfectivaAnual.setTasaInteres(redondear4Decimales(tasaMensual));
            tasaEfectivaAnual.setTasaPorcentaje(redondear4Decimales(tasaMensual/100));
            tasaEfectivaAnual.setUsuarioActualizacion(user.getId());
            tasaEfectivaAnual.setFechaActualizacion(LocalDateTime.now());

            response =  RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg(Constants.Msg.UPDATE)
                    .data(repository.save(tasaEfectivaAnual))
                    .build();
            return ResponseEntity.ok(response);
        }
        response = RespuestasDto.builder()
                .validate(false)
                .status(HttpStatus.NOT_FOUND.value())
                .msg(Constants.Msg.NOT_FOUND)
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);

    }
}
