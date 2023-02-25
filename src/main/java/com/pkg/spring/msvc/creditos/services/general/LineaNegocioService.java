package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.LineaNegocioDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.LineaNegocio;
import com.pkg.spring.msvc.creditos.interfaces.general.LineaNegocioInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.LineaNegocioRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LineaNegocioService implements LineaNegocioInterfaz {
    private final LineaNegocioRepository repository;

    public LineaNegocioService(LineaNegocioRepository repository) {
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
    public ResponseEntity<RespuestasDto> save(LineaNegocioDto item, JwtUsuario user) {
        LineaNegocio lineaDB = new LineaNegocio();
        lineaDB.setNombre(item.getNombre());
        lineaDB.setTipoFormula(item.getTipoFormula());
        lineaDB.setUsuarioCreacion(user.getId());
        RespuestasDto response  =  RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(lineaDB))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> update(LineaNegocioDto item, Long id, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(id);

        if(optional.isPresent()){
            var lineaDB = optional.get();
            lineaDB.setNombre(item.getNombre());
            lineaDB.setTipoFormula(item.getTipoFormula());
            lineaDB.setUsuarioActualizacion(user.getId());
            lineaDB.setFechaActualizacion(LocalDateTime.now());
            response =  RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg(Constants.Msg.UPDATE)
                    .data(repository.save(lineaDB))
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
