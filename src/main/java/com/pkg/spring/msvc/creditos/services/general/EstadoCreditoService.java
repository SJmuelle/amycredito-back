package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.EstadoCreditoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.EstadoCredito;
import com.pkg.spring.msvc.creditos.interfaces.general.EstadoCreditoInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.EstadoCreditoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EstadoCreditoService implements EstadoCreditoInterfaz {
    private final EstadoCreditoRepository repository;

    public EstadoCreditoService(EstadoCreditoRepository repository) {
        this.repository = repository;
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
    public ResponseEntity<RespuestasDto> getById(String id) {
        RespuestasDto response;
        var optional = repository.findById(id.toUpperCase());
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
    public ResponseEntity<RespuestasDto> save(EstadoCreditoDto item, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(item.getEstadoCredito());
        if (optional.isPresent()){
            response  =  RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.CONFLICT.value())
                    .msg(Constants.Msg.CONFLICT)
                    .build();
            return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
        }
        EstadoCredito estadoDB = new EstadoCredito();
        estadoDB.setNombre(item.getNombreEstadoCredito());
        estadoDB.setId(item.getEstadoCredito().toUpperCase());
        estadoDB.setUsuarioCreacion(user.getId());
        estadoDB.setFechaCreacion(LocalDateTime.now());
        response  =  RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(estadoDB))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> update(EstadoCreditoDto item, String id, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(id.toUpperCase());

        if(optional.isPresent()){
            EstadoCredito estadoDB = optional.get();
            estadoDB.setNombre(item.getNombreEstadoCredito());
            estadoDB.setUsuarioActualizacion(user.getId());
            estadoDB.setFechaActualizacion(LocalDateTime.now());
            response =  RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg(Constants.Msg.UPDATE)
                    .data(repository.save(estadoDB))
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
