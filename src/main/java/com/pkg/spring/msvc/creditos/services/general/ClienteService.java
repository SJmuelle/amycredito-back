package com.pkg.spring.msvc.creditos.services.general;

import com.pkg.spring.msvc.creditos.dto.credit.StepDatosBasicoDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.general.Cliente;
import com.pkg.spring.msvc.creditos.interfaces.general.ClienteInterfaz;
import com.pkg.spring.msvc.creditos.repository.general.ClienteRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ClienteService implements ClienteInterfaz {
    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public ResponseEntity<RespuestasDto> saveCliente(StepDatosBasicoDto datoBasico, JwtUsuario user) {
        Cliente clienteBD;
        Optional<Cliente> optional = repository.findById(datoBasico.getIdentificacion());
        SimpleDateFormat dateParser = new SimpleDateFormat ("dd/MM/yyyy");
        if (optional.isPresent()){
            clienteBD = optional.get();
            clienteBD.setPrimerNombre(datoBasico.getPrimerNombre());
            clienteBD.setSegundoNombre(datoBasico.getSegundoNombre());
            clienteBD.setPrimerApellido(datoBasico.getPrimerApellido());
            clienteBD.setSegundoApellido(datoBasico.getSegundoApellido());
            clienteBD.setFechaNacimiento(Timestamp.valueOf(datoBasico.getFechaNacimiento()));
            clienteBD.setDepartamentoNacimiento(datoBasico.getDepartamentoNacimiento());
            clienteBD.setCiudadNacimiento(datoBasico.getCiudadNacimiento());
            clienteBD.setFechaExpedicion(Timestamp.valueOf(datoBasico.getFechaExpedicion()));
            clienteBD.setDepartamentoExpedicion(datoBasico.getDepartamentoExpedicion());
            clienteBD.setCiudadExpedicion(datoBasico.getCiudadExpedicion());
            clienteBD.setUsuarioActualizacion(user.getId());
            clienteBD.setFechaActualizacion(LocalDateTime.now());

        }else{
            clienteBD = Cliente.builder()
                    .identificacion(datoBasico.getIdentificacion())
                    .tipoDocumento(Constants.TipoDoc.CEDULA_CIUDADANIA)
                    .primerNombre(datoBasico.getPrimerNombre())
                    .segundoNombre(datoBasico.getSegundoNombre())
                    .primerApellido(datoBasico.getPrimerApellido())
                    .segundoApellido(datoBasico.getSegundoApellido())
                    .nombreCompleto(datoBasico.getPrimerNombre()+" "+
                            datoBasico.getSegundoNombre()+" "+
                            datoBasico.getPrimerApellido()+" "+
                            datoBasico.getSegundoApellido())
                    .fechaNacimiento(Timestamp.valueOf(datoBasico.getFechaNacimiento()))
                    .departamentoNacimiento(datoBasico.getDepartamentoNacimiento())
                    .ciudadNacimiento(datoBasico.getCiudadNacimiento())
                    .fechaExpedicion(Timestamp.valueOf(datoBasico.getFechaExpedicion()))
                    .departamentoExpedicion(datoBasico.getDepartamentoExpedicion())
                    .ciudadExpedicion(datoBasico.getCiudadExpedicion())
                    .usuarioCreacion(user.getId())
                    .fechaCreacion(LocalDateTime.now())
                    .build();
        }
        Cliente result = repository.save(clienteBD);
        RespuestasDto resp = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.CREATED.value())
                .msg("OK")
                .data(result)
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> getById(String identificacion) {
        RespuestasDto response;
        var optional = this.repository.findById(identificacion);
        if(optional.isEmpty()){
            response = RespuestasDto.builder()
                                            .validate(false)
                                            .status(HttpStatus.NO_CONTENT .value())
                                            .msg(Constants.Msg.NO_CONTENT)
                                            .build();
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);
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

