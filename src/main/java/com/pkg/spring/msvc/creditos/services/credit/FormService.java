package com.pkg.spring.msvc.creditos.services.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.entity.credit.IdClass.TerceroId;
import com.pkg.spring.msvc.creditos.entity.credit.Referencia;
import com.pkg.spring.msvc.creditos.entity.credit.Solicitud;
import com.pkg.spring.msvc.creditos.entity.credit.Tercero;
import com.pkg.spring.msvc.creditos.entity.general.Cliente;
import com.pkg.spring.msvc.creditos.interfaces.credit.FormInterfaz;
import com.pkg.spring.msvc.creditos.repository.credit.ReferenciaRepository;
import com.pkg.spring.msvc.creditos.repository.credit.SolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.credit.TerceroRepository;
import com.pkg.spring.msvc.creditos.repository.general.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.sql.Timestamp;
import java.util.Optional;

@Service
public class FormService implements FormInterfaz {

    private final ClienteRepository repositoryCliente;
    private final SolicitudRepository  repositorySolicitud;
    private final TerceroRepository repositoryTercero;
    private final ReferenciaRepository repositoryReferencia;

    public FormService(ClienteRepository repository,
                       SolicitudRepository  repositorySolicitud,
                       TerceroRepository repositoryTercero,
                       ReferenciaRepository repositoryReferencia) {
        this.repositoryCliente = repository;
        this.repositorySolicitud = repositorySolicitud;
        this.repositoryTercero = repositoryTercero;
        this.repositoryReferencia = repositoryReferencia;
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosBasicos(StepDatosBasicoDto datoBasico) {

        var solicitudDb = repositorySolicitud.save(Solicitud.builder()
                                                    .identificacion(datoBasico.getIdentificacion())
                                                    .build());

        Cliente clienteBD;
        Optional<Cliente> optional = repositoryCliente.findById(datoBasico.getIdentificacion());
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

        }else{
            clienteBD = Cliente.builder()
                    .identificacion(datoBasico.getIdentificacion())
                    .tipoDocumento("CC")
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
                    .build();
        }

        repositoryCliente.save(clienteBD);


        repositoryTercero.save(Tercero.builder()
                                        .numerCredito(solicitudDb.getNumeroCredito())
                                        .identificacion(datoBasico.getIdentificacion())
                                        .tipo("T")
                                        .build());

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(solicitudDb)
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    @Transactional
    public ResponseEntity<RespuestasDto> stepDatosContato(StepDatosContactoDto step) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());



        if(optionalSolicitud.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();

        var optionalTercero =  repositoryTercero.findById(TerceroId.builder()
                                                            .numerCredito(solicitudDB.getNumeroCredito())
                                                            .identificacion(solicitudDB.getIdentificacion())
                                                            .tipo("T")
                                                            .build());

        if(optionalTercero.isEmpty()){
            response = RespuestasDto.builder()
                                    .validate(false)
                                    .status(HttpStatus.BAD_REQUEST.value())
                                    .msg("No se encontro la solicitud ingresada")
                                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Tercero terceroDB = optionalTercero.get();

        terceroDB.setCorreoContacto(step.getCorreoContacto());
        terceroDB.setCelularContacto(step.getCelularContacto());
        terceroDB.setTelefonoContacto(step.getTelefonoContacto());
        terceroDB.setDptoContacto(step.getDptoResidenciaContacto());
        terceroDB.setCiudadContacto(step.getCiudadResidenciaContacto());
        terceroDB.setBarrioContacto(Long.parseLong(step.getBarrioResidenciaContacto()));
        terceroDB.setDireccionContacto(step.getDptoResidenciaContacto());

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryTercero.save(terceroDB))
                .build();

        return ResponseEntity.ok(resp);

    }

    @Override
    @Transactional
    public ResponseEntity<RespuestasDto> stepDatosLaboral(StepDatosLaboralDto step) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if(optionalSolicitud.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();

        solicitudDB.setEgreso(Double.valueOf(step.getEgreso()));
        solicitudDB.setIngreso(Double.valueOf(step.getIngreso()));

        repositorySolicitud.save(solicitudDB);

        var optionalTercero =  repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if(optionalTercero.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Tercero terceroDB = optionalTercero.get();

        terceroDB.setActividadEconomica(step.getActividadEconomica());
        terceroDB.setEmpresa(step.getEmpresa());
        terceroDB.setTipoContrato(step.getTipoContrato());
        terceroDB.setCargo(step.getCargo());
        terceroDB.setSalario(Double.valueOf(step.getSalario()));
        terceroDB.setValorPension(Double.valueOf(step.getValorPasion()));
        terceroDB.setMotivoPension(step.getMotivoPensionado());
        terceroDB.setValorActividad(Double.valueOf(step.getValorActividad()));
        terceroDB.setDescripcionActividadEconomica(step.getDescipcionActividadEconomica());

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryTercero.save(terceroDB))
                .build();

        return ResponseEntity.ok(resp);

    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosCredito(StepDatosCreditoDto step) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if(optionalSolicitud.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();

        solicitudDB.setPlazo(step.getPlazo());
        solicitudDB.setValorSolicitado(Double.valueOf(step.getMonto()));
        solicitudDB.setValorCuota(Double.valueOf(step.getCuotaMensual()));

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositorySolicitud.save(solicitudDB))
                .build();

        return ResponseEntity.ok(resp);

    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosDesembolso(StepDatosDesembolsoDto step) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if(optionalSolicitud.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud solicitudDB = optionalSolicitud.get();

        var optionalTercero =  repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if(optionalTercero.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Tercero terceroDB = optionalTercero.get();

        terceroDB.setTipoDesembolso(step.getTipoDesembolso());
        terceroDB.setTipoCuenta(step.getTipoCuenta());
        terceroDB.setNumeroCuenta(step.getNumeroCuenta());
        terceroDB.setBilleteraMovil(step.getBilleteraMovil());

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryTercero.save(terceroDB))
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosFormaDePago(StepDatosFormaDePagoDto step) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if(optionalSolicitud.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud solicitudDB = optionalSolicitud.get();

        var optionalTercero =  repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if(optionalTercero.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Tercero terceroDB = optionalTercero.get();

        terceroDB.setTipoCuota(step.getTipoCuota());
        terceroDB.setTarjetaEmbargada(step.getTarjetaEmbargada());
        terceroDB.setClaveTarjeta(step.getClaveTarjeta());

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryTercero.save(terceroDB))
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosReferencia(StepDatosReferenciaDto step, Optional<Long> optionalId) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if(optionalSolicitud.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud solicitudDB = optionalSolicitud.get();
        Referencia  referenciaDB;
        if (optionalId.isEmpty()) {
            referenciaDB = Referencia.builder()
                    .numeroSolicitud(solicitudDB.getNumeroCredito())
                    .identificacion(solicitudDB.getIdentificacion())
                    .primerNombre(step.getPrimerNombre())
                    .segundoNombre(step.getSegundoNombre())
                    .primerApellido(step.getPrimerApellido())
                    .segundoApellido(step.getSegundoApellido())
                    .celular(step.getCelular())
                    .tipoReferencia(step.getTipoReferencia())
                    .parentesco(step.getParentesco())
                    .email(step.getCorreoReferencia())
                    .estado("A")
                    .build();
        }else{
            var optionalDB = repositoryReferencia
                                .findByNumeroSolicitudAndIdRerefencia(solicitudDB.getNumeroCredito(),
                                                                      optionalId.get().longValue());

            if(optionalDB.isEmpty()){
                response = RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("No se encontro la referencia.")
                        .build();
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            referenciaDB = optionalDB.get();
            referenciaDB.setPrimerNombre(step.getPrimerNombre());
            referenciaDB.setSegundoNombre(step.getSegundoNombre());
            referenciaDB.setPrimerApellido(step.getPrimerApellido());
            referenciaDB.setSegundoApellido(step.getSegundoApellido());
            referenciaDB.setCelular(step.getCelular());
            referenciaDB.setTipoReferencia(step.getTipoReferencia());
            referenciaDB.setParentesco(step.getParentesco());
            referenciaDB.setEmail(step.getCorreoReferencia());

        }
        repositoryReferencia.save(referenciaDB);


        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryReferencia.findByNumeroSolicitudAndEstado(solicitudDB.getNumeroCredito(),"A"))
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> getReferencia(Long numeroCredito) {

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryReferencia.findByNumeroSolicitudAndEstado(numeroCredito,"A"))
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> anularReferencia(Long numeroCredito, Long idReferencia) {
        RespuestasDto response;
        var optional = repositoryReferencia.findByNumeroSolicitudAndIdRerefencia(numeroCredito,idReferencia);

        if (optional.isEmpty()){
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontro la referencia")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Referencia referenciaDB = optional.get();
        referenciaDB.setEstado("I");
        repositoryReferencia.save(referenciaDB);

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryReferencia.findByNumeroSolicitudAndEstado(numeroCredito,"A"))
                .build();

        return ResponseEntity.ok(response);
    }

}
