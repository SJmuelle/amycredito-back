package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.general.ArchivoDigitalDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.interfaces.general.ArchivoDigitalInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.ArchivoDigitalRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ArchivoDigitalService implements ArchivoDigitalInterfaz {
    private final ArchivoDigitalRepository repository;

    public ArchivoDigitalService(ArchivoDigitalRepository repository) {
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
    public ResponseEntity<RespuestasDto> save(ArchivoDigitalDto item, JwtUsuario user) {
        ArchivoDigital archivoDB = new ArchivoDigital();
        archivoDB.setLineaNegocio(item.getLineaNegocio());
        archivoDB.setCategoriaArchivo(item.getCategoriaArchivo());
        archivoDB.setNombreFile(item.getNombreArchivo());
        archivoDB.setRutaArchivo(item.getRutaArchivo());
        archivoDB.setDescripcion(item.getDescripcion());
        archivoDB.setVisible(item.getVisible());
        archivoDB.setRequeridoCliente(item.getRequeridoCliente());
        archivoDB.setRequeridoFabrica(item.getRequeridoFabrica());
        archivoDB.setUsuarioCreacion(user.getId());
        RespuestasDto response  =  RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(archivoDB))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> update(ArchivoDigitalDto item, Long id, JwtUsuario user) {
        RespuestasDto response;
        var optional = repository.findById(id);

        if(optional.isPresent()){
            var archivoDB = optional.get();
            archivoDB.setLineaNegocio(item.getLineaNegocio());
            archivoDB.setCategoriaArchivo(item.getCategoriaArchivo());
            archivoDB.setNombreFile(item.getNombreArchivo());
            archivoDB.setRutaArchivo(item.getRutaArchivo());
            archivoDB.setDescripcion(item.getDescripcion());
            archivoDB.setVisible(item.getVisible());
            archivoDB.setRequeridoCliente(item.getRequeridoCliente());
            archivoDB.setRequeridoFabrica(item.getRequeridoFabrica());
            archivoDB.setUsuarioActualizacion(user.getId());
            archivoDB.setFechaActualizacion(LocalDateTime.now());
            response =  RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg(Constants.Msg.UPDATE)
                    .data(repository.save(archivoDB))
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
