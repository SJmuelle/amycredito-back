package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.BancosDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.EntidadBancaria;
import com.pkg.spring.msvc.creditos.interfaces.general.EntidadesBancariasInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.EntidadBancariaRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class EntidadesBancariasService implements EntidadesBancariasInterfaz {
    private final EntidadBancariaRepository repository;

    public EntidadesBancariasService(EntidadBancariaRepository repository) {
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
                    .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted("Entidades bancarias"))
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
                    .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted("Entidad Bancaria"))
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
    public ResponseEntity<RespuestasDto> save(BancosDto item, JwtUsuario user) {
        EntidadBancaria bancoDB = new EntidadBancaria();
        bancoDB.setCodigoBanco(item.getId());
        bancoDB.setEstadoReg(Constants.EstadoReg.REG_ACTIVO);
        bancoDB.setUsuarioCreacion(user.getId());
        bancoDB.setFechaCreacion(LocalDateTime.now());
        bancoDB.setEntidadBancaria(item.getNombre());
        RespuestasDto response  =  RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(bancoDB))
                .build();
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<RespuestasDto> update(BancosDto item, Long id, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(id);

        if(optional.isPresent()) {
            EntidadBancaria bancoDB = optional.get();
            bancoDB.setCodigoBanco(item.getId());
            bancoDB.setEntidadBancaria(item.getNombre());
            bancoDB.setUsuarioActualizacion(user.getId());
            bancoDB.setFechaActualizacion(LocalDateTime.now());
            response =  RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg(Constants.Msg.UPDATE)
                    .data(repository.save(bancoDB))
                    .build();
            return ResponseEntity.ok(response);
        }

        response = RespuestasDto.builder()
                .validate(false)
                .status(HttpStatus.NOT_FOUND.value())
                .msg(Constants.Msg.NOT_FOUND.formatted("entidad bancaria"))
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);

    }

}
