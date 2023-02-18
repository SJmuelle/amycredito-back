package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.interfaces.general.DepartamentoInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.DepartamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class DepartamentoService implements DepartamentoInterfaz {
    @Autowired
    private DepartamentoRepository repository;
    @Override
    public ResponseEntity<RespuestasDto> getAll() {
        RespuestasDto resp= RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repository.findAll())
                .build();
        return ResponseEntity.ok(resp);
    }
}
