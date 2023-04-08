package com.pkg.spring.msvc.creditos.services.security;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.security.UsuarioDto;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.interfaces.security.UsuarioInterfaz;
import com.pkg.spring.msvc.creditos.repository.security.UsuarioRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements UsuarioInterfaz {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAll() {
        RespuestasDto response;

        List<Usuario> list = repository.findAll();

        if (list.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontraron registros.")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }
        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("Registro obtenidos exitosamente.")
                .data(list)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getById(String identificacion) {
        RespuestasDto response;
        Optional<Usuario> userBD = repository.findById(identificacion);
        if (userBD.isPresent()){
            response = RespuestasDto.builder()
                                    .validate(true)
                                    .status(HttpStatus.OK.value())
                                    .msg("Registro obtenido exitosamente.")
                                    .data(userBD.get())
                                    .build();
            return ResponseEntity.ok(response);
        }

        response = RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg("Registro no encontrado.")
                    .data(null)
                    .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getByIdInfoLogin(String identificacion) {
        RespuestasDto response;
        Optional<Usuario> userBD = repository.findById(identificacion);
        if (userBD.isPresent()){
            Usuario  src = userBD.get();

            response = RespuestasDto.builder()
                                    .validate(true)
                                    .status(HttpStatus.OK.value())
                                    .msg("Registro obtenido exitosamente.")
                                    .data(JwtUsuario.builder()
                                            .id(src.getIdentificacion())
                                            .userName(src.getUserName())
                                            .email(src.getEmail())
                                            .name(src.getNombre())
                                            .type(src.getTipoUsuario())
                                            .avatar(src.getAvatarUsuario())
                                            .status("A")
                                            .build())
                                    .build();
            return ResponseEntity.ok(response);
        }

        response = RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .msg("Registro no encontrado.")
                    .data(null)
                    .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> save(Usuario usuario, JwtUsuario user) {

        Usuario userBD = repository.save(usuario);

        return ResponseEntity.ok(RespuestasDto.builder()
                                                .validate(true)
                                                .status(HttpStatus.OK.value())
                                                .msg("Registro Guardado Exitosamente")
                                                .data(userBD ).build());
    }

    @Override
    public ResponseEntity<RespuestasDto> update(UsuarioDto usuario, String identificacion, JwtUsuario user) {
        RespuestasDto response;
        Optional<Usuario> userBD = repository.findById(identificacion);
        if (!userBD.isPresent()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .data(userBD.get())
                    .build();
            return ResponseEntity.ok(response);
        }
        Usuario usuarioDB = userBD.get();
        usuarioDB.setNombre(usuario.getNombreCompleto());
        usuarioDB.setCelular(usuario.getCelular());
        usuarioDB.setEmail(usuario.getCelular());
        usuarioDB.setUserName(usuario.getUserName());
        return null;
    }
}
