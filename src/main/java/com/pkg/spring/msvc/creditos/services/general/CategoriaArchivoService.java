package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.CategoriaAchivoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.CategoriaArchivo;
import com.pkg.spring.msvc.creditos.interfaces.general.CategoriaArchivoInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.CategoriaArchivoRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CategoriaArchivoService implements CategoriaArchivoInterfaz {
    private final CategoriaArchivoRepository repository;

    public CategoriaArchivoService(CategoriaArchivoRepository repository) {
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
    public ResponseEntity<RespuestasDto> save(CategoriaAchivoDto item, JwtUsuario user) {
        CategoriaArchivo categoriaDB = new CategoriaArchivo();
        categoriaDB.setNombre(item.getNombreCategoria());
        categoriaDB.setLineaNegocio(item.getLineaNegocio());
        categoriaDB.setUsuarioCreacion(user.getId());
        RespuestasDto response  =  RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(categoriaDB))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> update(CategoriaAchivoDto item, Long id, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(id);

        if(optional.isPresent()){
            CategoriaArchivo categoriaDB = optional.get();
            categoriaDB.setNombre(item.getNombreCategoria());
            categoriaDB.setLineaNegocio(item.getLineaNegocio());
            categoriaDB.setUsuarioActualizacion(user.getId());
            categoriaDB.setFechaActualizacion(LocalDateTime.now());
            response =  RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg(Constants.Msg.UPDATE)
                    .data(repository.save(categoriaDB))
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
