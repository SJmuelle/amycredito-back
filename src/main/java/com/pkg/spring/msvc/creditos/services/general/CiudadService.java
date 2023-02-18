package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.general.Departamento;
import com.pkg.spring.msvc.creditos.interfaces.general.CiudadInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.CiudadRepository;
import com.pkg.spring.msvc.creditos.repository.general.DepartamentoRepository;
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
        Optional<Departamento> dpto = repositoryDpto.findById(departamento);
        RespuestasDto resp= RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repository.findByDepartamento(dpto.get()))
                .build();
        return ResponseEntity.ok(resp);
    }
}
