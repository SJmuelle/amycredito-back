package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Departamento;
import com.pkg.spring.msvc.creditos.interfaces.general.CiudadInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.CiudadRepository;
import com.pkg.spring.msvc.creditos.repository.general.DepartamentoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CiudadService implements CiudadInterfaz {
    @Autowired
    private CiudadRepository repository;
    @Autowired
    private DepartamentoRepository repositoryDpto;
    @Override
    public ResponseEntity<RespuestasDto> getAllByDepartamento(String departamento) {
        RespuestasDto response;

        Optional<Departamento> dpto = repositoryDpto.findById(departamento);
        if (dpto.isEmpty()){
            response= RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(dpto.get())
                .build();
        return ResponseEntity.ok(response);
    }
}
