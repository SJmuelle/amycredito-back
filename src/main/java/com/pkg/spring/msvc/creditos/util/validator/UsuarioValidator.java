package com.pkg.spring.msvc.creditos.util.validator;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.UsuarioDto;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.repository.security.UsuarioRepository;
import com.pkg.spring.msvc.creditos.util.general.Common;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.util.Optional;

@Service
public class UsuarioValidator {
    private final UsuarioRepository repository;

    public UsuarioValidator(UsuarioRepository repository) {
        this.repository = repository;
    }

    public RespuestasDto validate(UsuarioDto dto, BindingResult result) {
        if(result.hasErrors()) {
            return Common.jsonToValidate(result);
        }

        Optional<Usuario> userDB = repository.findByUserNameOrEmail(dto.getUserName(), dto.getEmail());

        if (userDB.isPresent()){
            return RespuestasDto.builder()
                    .validate(!userDB.isPresent())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("El UserName o Email ya existe.")
                    .build();
        }
        userDB = repository.findById(dto.getIdentificacion());
        if (userDB.isPresent()){
            return RespuestasDto.builder()
                    .validate(!userDB.isPresent())
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("Ya se ecnuentra registrado.")
                    .build();
        }

        return RespuestasDto.builder()
                .validate(!userDB.isPresent())
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(Usuario.builder()
                        .nombre(dto.getNombreCompleto())
                        .celular(dto.getCelular())
                        .email(dto.getEmail())
                        .identificacion(dto.getIdentificacion())
                        .tipoUsuario(dto.getTipoUsuario())
                        .userName(dto.getUserName())
                        .password(dto.getPassword()).build()).build();
    }
}
