package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Departamento;
import com.pkg.spring.msvc.creditos.interfaces.general.CiudadInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.CiudadRepository;
import com.pkg.spring.msvc.creditos.repository.general.DepartamentoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CiudadService implements CiudadInterfaz {
    private final CiudadRepository repository;
    private final DepartamentoRepository repositoryDpto;

    public CiudadService(CiudadRepository repository, DepartamentoRepository repositoryDpto) {
        this.repository = repository;
        this.repositoryDpto = repositoryDpto;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllByDepartamento(String departamento) {
        RespuestasDto response;

        Optional<Departamento> dpto = repositoryDpto.findById(departamento);
        if (dpto.isEmpty()){
            response= RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND + " Departamento")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        var optional = repository.findByDepartamento(dpto.get());
        if (optional.isEmpty()){
            response= RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND+" ciudades")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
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
    public ResponseEntity<RespuestasDto> getAllByCiudad() {
        RespuestasDto response;

        var list = repository.findAll(Sort.by(Sort.Order.asc("nombre")));
        if (list.isEmpty()){
            response= RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND+" ciudades")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(list)
                .build();
        return ResponseEntity.ok(response);
    }

}
