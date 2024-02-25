package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.GenericDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Generica;
import com.pkg.spring.msvc.creditos.entity.general.RecursoApi;
import com.pkg.spring.msvc.creditos.interfaces.general.GenericaInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.DepartamentoRepository;
import com.pkg.spring.msvc.creditos.repository.general.GenericaRepository;
import com.pkg.spring.msvc.creditos.repository.general.RecursoApiRepository;
import com.pkg.spring.msvc.creditos.repository.general.TipoFormulaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class GenericaService implements GenericaInterfaz {
    private final GenericaRepository repository;
    private final RecursoApiRepository repositoryRecurso;
    private final DepartamentoRepository repositoryDepartamento;

    private final TipoFormulaRepository repositoryTipoFormula;

    public GenericaService(GenericaRepository repository,
                           RecursoApiRepository repositoryRecurso,
                           DepartamentoRepository repositoryDepartamento,
                           TipoFormulaRepository repositoryTipoFormula) {
        this.repository = repository;
        this.repositoryRecurso = repositoryRecurso;
        this.repositoryDepartamento = repositoryDepartamento;
        this.repositoryTipoFormula = repositoryTipoFormula;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllCargueInicial(String api, String entidad) {
        Map<String, Object> list = new HashMap<>();
        var optional = repositoryRecurso.findByApiAndEntidad(api.toUpperCase(), entidad.toUpperCase());
        if (optional.isPresent()) {
            optional.get().forEach(e -> {
                if (e.getTipo().equals("G")) {
                    var d = repository.findByTable(e.getPropiedad()).get().stream().map((generica -> {
                        return GenericDto.builder().nombre(generica.getDescripcion())
                                .id(generica.getCode()).build();
                    }));
                    list.put(e.getCampo(), d);
                } else {
                    switch (e.getPropiedad()) {
                        case "DEPARTAMENTOS":
                            list.put(e.getCampo(), repositoryDepartamento.findAll());
                            break;
                        case "TIPO-FORMULA":
                            var d = repositoryTipoFormula.findAll().stream().map((generica -> {
                                return GenericDto.builder().nombre(generica.getTipoFormula())
                                        .id(generica.getTipoFormulaId())
                                        .tasaInteres(generica.getTasaInteres())
                                        .porcentajeInteres(generica.getPorcentajeInteres()).build();
                            }));
                            list.put(e.getCampo(), d);
                            break;
                        default:
                            break;
                    }

                }
            });
        }
        RespuestasDto resp = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(list)
                .build();
        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> create(Generica item) {
        RespuestasDto resp = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repository.save(item))
                .build();
        return ResponseEntity.ok(resp);
    }

    @Override
    public String getValorConstante(String entidad, String valor) {
        return repository.findByTableAndCode(entidad,valor).get().getData();
    }
}
