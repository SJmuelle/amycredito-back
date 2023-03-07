package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.interfaces.general.BarrioInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.BarrioRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BarrioService implements BarrioInterfaz {

    private final BarrioRepository repository;

    public BarrioService(BarrioRepository repository) {
        this.repository = repository;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllByCiudad(String ciudad) {
        RespuestasDto response;
        var optional = repository.findByCiudadId(ciudad);
        if (optional.isEmpty()){
            response= RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND+" barrios")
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
}
