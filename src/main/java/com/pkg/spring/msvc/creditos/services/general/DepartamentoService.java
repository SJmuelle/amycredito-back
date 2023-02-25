package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.interfaces.general.DepartamentoInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.DepartamentoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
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

        RespuestasDto response;
        var optional =repository.findAll();
        if (optional.isEmpty()){
            response= RespuestasDto.builder()
                                    .validate(false)
                                    .status(HttpStatus.NOT_FOUND.value())
                                    .msg(Constants.Msg.NOT_FOUND)
                                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        response= RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(optional)
                .build();
        return ResponseEntity.ok(response);
    }
}
