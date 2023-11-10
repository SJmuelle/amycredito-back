package com.pkg.spring.msvc.creditos.services.security;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.security.UsuarioDto;
import com.pkg.spring.msvc.creditos.entity.security.Rol;
import com.pkg.spring.msvc.creditos.entity.security.RolUsuario;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.interfaces.security.UsuarioInterfaz;
import com.pkg.spring.msvc.creditos.repository.security.RolesRepository;
import com.pkg.spring.msvc.creditos.repository.security.RolesUsuarioRepository;
import com.pkg.spring.msvc.creditos.repository.security.UsuarioRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class UsuarioService implements UsuarioInterfaz {

    private final UsuarioRepository repository;
    private final RolesRepository rolesRepository;
    private final RolesUsuarioRepository rolesUsuarioRepository;

    public UsuarioService(UsuarioRepository repository, RolesRepository rolesRepository, RolesUsuarioRepository rolesUsuarioRepository) {
        this.repository = repository;
        this.rolesRepository = rolesRepository;
        this.rolesUsuarioRepository = rolesUsuarioRepository;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAll() {
        RespuestasDto response;

        List<Usuario> list = repository.findAll();

        if (list.isEmpty()) {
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
        if (userBD.isPresent()) {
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
        if (userBD.isPresent()) {
            Usuario src = userBD.get();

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
        if (Constants.TipoUsuario.EMPLEADO.equals(userBD.getTipoUsuario())) {
            RespuestasDto info = saveRolUsuario(userBD, Constants.RolSteps.STEP_FLUJO_COMPLETO);
            if (!info.getValidate()){
                return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(info);
            }
        }
        return ResponseEntity.ok(RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("Registro Guardado Exitosamente")
                .data(userBD).build());
    }

    private RespuestasDto saveRolUsuario(Usuario userBD, Long rolId) {
        Optional<Rol> opRolDB = rolesRepository.findById(rolId);
        if (opRolDB.isEmpty()) {
            return RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.OK.value())
                            .msg("No se encontro informacion del rol.")
                            .data(null)
                            .build();
        }
        Optional<RolUsuario> opRolUser = rolesUsuarioRepository.findByRolAndUsuario(opRolDB.get(), userBD);
        RolUsuario rolUsuario = new RolUsuario();
        if(opRolUser.isPresent()){
            rolUsuario = opRolUser.get();
        }
        rolUsuario.setUsuario(userBD);
        rolUsuario.setRol(opRolDB.get());
        rolesUsuarioRepository.save(rolUsuario);
        return RespuestasDto.builder().validate(true).build();
    }

    @Override
    public ResponseEntity<RespuestasDto> update(UsuarioDto usuario, String identificacion, JwtUsuario user) {
        RespuestasDto response;
        if (Objects.nonNull(usuario.getRolesUsuario()) && usuario.getRolesUsuario().length > 0
                && Constants.TipoUsuario.CLIENTE.equals(usuario.getTipoUsuario())) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("El tipo de usuario cliente no esta permitido para parametrizar roles.")
                    .build();
            return ResponseEntity.ok(response);
        }

        Optional<Usuario> userBD = repository.findById(identificacion);
        if (!userBD.isPresent()) {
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
        usuarioDB.setEmail(usuario.getEmail());
        usuarioDB.setUserName(usuario.getUserName());
        usuarioDB.setTipoUsuario(usuario.getTipoUsuario());
        usuarioDB.setPassword(usuario.getPassword());
        repository.save(usuarioDB);
        if (Constants.TipoUsuario.EMPLEADO.equals(usuarioDB.getTipoUsuario()) &&
                Objects.nonNull(usuario.getRolesUsuario()) && usuario.getRolesUsuario().length > 0) {
            for (Long rolId : usuario.getRolesUsuario()){
                RespuestasDto info = saveRolUsuario(usuarioDB, rolId);
                if (!info.getValidate()){
                    return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(info);
                }
            }
        }
        return ResponseEntity.ok(RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.UPDATE)
                .data(userBD).build());
    }
}
