package com.pkg.spring.msvc.creditos.services.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.LineaNegocioDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.general.StepsDto;
import com.pkg.spring.msvc.creditos.dto.security.IStepStgAnt;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.system.MensajeDto;
import com.pkg.spring.msvc.creditos.emuns.FormatoFechaEmun;
import com.pkg.spring.msvc.creditos.entity.credit.*;
import com.pkg.spring.msvc.creditos.entity.credit.IdClass.TerceroId;
import com.pkg.spring.msvc.creditos.entity.finanza.CausacionCredito;
import com.pkg.spring.msvc.creditos.entity.finanza.InterfazIntegracion;
import com.pkg.spring.msvc.creditos.entity.general.*;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.interfaces.credit.FormInterfaz;
import com.pkg.spring.msvc.creditos.interfaces.utility.MensajeInterfaz;
import com.pkg.spring.msvc.creditos.repository.credit.*;
import com.pkg.spring.msvc.creditos.repository.general.*;
import com.pkg.spring.msvc.creditos.repository.security.RolesUsuarioRepository;
import com.pkg.spring.msvc.creditos.repository.security.UsuarioRepository;
import com.pkg.spring.msvc.creditos.services.finanza.InterfazIntegracionService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class FormService implements FormInterfaz {
    private final ClienteRepository repositoryCliente;
    private final SolicitudRepository repositorySolicitud;
    private final TerceroRepository repositoryTercero;
    private final ReferenciaRepository repositoryReferencia;
    private final PlanPagoService planPagoService;
    private final GenericaRepository genericaRepository;
    private final EstadoCreditoRepository estadoCreditoRepository;
    private final CreditExcelRepository creditExcelRepository;
    private final HistoricoAbonoExcelRepository historicoAbonoExcelRepository;
    private final UsuarioRepository usuarioRepository;
    private final RolesUsuarioRepository rolesUsuarioRepository;
    private final StepLineaNegocioRepository stepLineaNegocioRepository;
    private final LineaNegocioRepository lineaNegocioRepository;
    private final SimulacionRepository simulacionRepository;
    private final CiudadRepository ciudadRepository;
    private final MensajeInterfaz mensajeService;
    private final InterfazIntegracionService integracionService;

    @Override
    public ResponseEntity<RespuestasDto> stepDatosBasicos(StepDatosBasicoDto datoBasico, JwtUsuario user) {
        Solicitud solicitudDb;
        Tercero tercero;
        RespuestasDto response;
        if (datoBasico.getNumeroSolicitud() == null) {

            solicitudDb = new Solicitud();
            solicitudDb.setIdentificacion(datoBasico.getIdentificacion());
            solicitudDb.setLineaNegocio(LineaNegocio.builder().id(datoBasico.getLineaNegocio()).build());
            solicitudDb.setUsuarioCreacion(user.getId());

            String periodo = Common.getFechaMod(new Date(), FormatoFechaEmun.YYYYMM);
            solicitudDb.setPeriodo(periodo);

            if(!Objects.isNull(datoBasico.getIdSimulacion())){
                Optional<Simulacion> opSimulacion = simulacionRepository.findById(datoBasico.getIdSimulacion());
                if(opSimulacion.isPresent()) {
                    solicitudDb.setPlazo(opSimulacion.get().getPlazo());
                    solicitudDb.setValorSolicitado(Double.valueOf(opSimulacion.get().getMonto()));
                    solicitudDb.setMonto(Double.valueOf(opSimulacion.get().getMonto()));
                    solicitudDb.setValorCuota(Double.valueOf(opSimulacion.get().getValorCuota()));
                    solicitudDb.setTipoFormula(opSimulacion.get().getTipoFormula());
                    solicitudDb.setTipoSimulacion(opSimulacion.get().getTipoSimulacion());
                    solicitudDb.setNroSimuacion(datoBasico.getIdSimulacion());
                }
            }
            solicitudDb = repositorySolicitud.save(solicitudDb);


            tercero = new Tercero();
            tercero.setNumerCredito(solicitudDb.getNumeroCredito());
            tercero.setIdentificacion(datoBasico.getIdentificacion());
            tercero.setTipo("T");
            tercero.setUsuarioCreacion(user.getId());
            tercero.setFechaCreacion(LocalDateTime.now());
        } else {
            var optional = repositorySolicitud.findById(datoBasico.getNumeroSolicitud());
            if (optional.isEmpty()) {
                response = RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.BAD_REQUEST.value())
                        .msg("No se encontro la solicitud ingresada")
                        .build();
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            solicitudDb = optional.get();


            var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                    .numerCredito(solicitudDb.getNumeroCredito())
                    .identificacion(solicitudDb.getIdentificacion())
                    .tipo("T")
                    .build());

            if (optionalTercero.isEmpty()) {
                response = RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.BAD_REQUEST.value())
                        .msg("No se encontro la solicitud ingresada")
                        .build();

                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
            }
            tercero = optionalTercero.get();
        }

        ingresarClienteDB(datoBasico, user);

        repositoryTercero.save(tercero);

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(solicitudDb)
                .build();

        return ResponseEntity.ok(response);
    }

    private void ingresarClienteDB(StepDatosBasicoDto datoBasico, JwtUsuario user) {
        Cliente clienteBD;
        Optional<Cliente> optional = repositoryCliente.findById(datoBasico.getIdentificacion());
        if (optional.isPresent()) {
            clienteBD = optional.get();
            if((!"CC".equals(datoBasico.getTipoIdentificacion()))) {
                clienteBD.setNombreCompleto(datoBasico.getNombreCompleto());
            }else {
                clienteBD.setFechaNacimiento(Timestamp.valueOf(datoBasico.getFechaNacimiento()));
                clienteBD.setDepartamentoNacimiento(datoBasico.getDepartamentoNacimiento());
                clienteBD.setCiudadNacimiento(datoBasico.getCiudadNacimiento());
                clienteBD.setFechaExpedicion(Timestamp.valueOf(datoBasico.getFechaExpedicion()));
                clienteBD.setDepartamentoExpedicion(datoBasico.getDepartamentoExpedicion());
                clienteBD.setCiudadExpedicion(datoBasico.getCiudadExpedicion());

                clienteBD.setNombreCompleto(datoBasico.getPrimerNombre() + " " +
                        (datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "") + " " +
                        datoBasico.getPrimerApellido() + " " +
                        (datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : ""));
            }
            clienteBD.setPrimerNombre(datoBasico.getPrimerNombre());
            clienteBD.setSegundoNombre(datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "");
            clienteBD.setPrimerApellido(datoBasico.getPrimerApellido());
            clienteBD.setSegundoApellido(datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : "");
            clienteBD.setUsuarioActualizacion(user.getId());
            clienteBD.setFechaActualizacion(LocalDateTime.now());
        } else {
            clienteBD = Cliente.builder()
                    .identificacion(datoBasico.getIdentificacion())
                    .tipoDocumento(Objects.isNull(datoBasico.getTipoIdentificacion())?"CC": datoBasico.getTipoIdentificacion())
                    .primerNombre(datoBasico.getPrimerNombre())
                    .segundoNombre(datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "")
                    .primerApellido(datoBasico.getPrimerApellido())
                    .segundoApellido(datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : "")
                    .fechaCreacion(LocalDateTime.now())
                    .usuarioCreacion(user.getId())
                    .build();

            if((!"CC".equals(datoBasico.getTipoIdentificacion()))) {
                clienteBD.setNombreCompleto(datoBasico.getNombreCompleto());
            }else {
                clienteBD.setFechaNacimiento(Timestamp.valueOf(datoBasico.getFechaNacimiento()));
                clienteBD.setDepartamentoNacimiento(datoBasico.getDepartamentoNacimiento());
                clienteBD.setCiudadNacimiento(datoBasico.getCiudadNacimiento());
                clienteBD.setFechaExpedicion(Timestamp.valueOf(datoBasico.getFechaExpedicion()));
                clienteBD.setDepartamentoExpedicion(datoBasico.getDepartamentoExpedicion());
                clienteBD.setCiudadExpedicion(datoBasico.getCiudadExpedicion());

                clienteBD.setNombreCompleto(datoBasico.getPrimerNombre() + " " +
                        (datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "") + " " +
                        datoBasico.getPrimerApellido() + " " +
                        (datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : ""));
            }
        }

        repositoryCliente.save(clienteBD);
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosContato(StepDatosContactoDto step, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();
        solicitudDB.setStepFormulario(2);
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        repositorySolicitud.save(solicitudDB);

        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if (optionalTercero.isEmpty()) {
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
        terceroDB.setBarrioContacto(step.getBarrioResidenciaContacto());
        terceroDB.setDireccionContacto(step.getDireccionResidenciaContacto());
        terceroDB.setUsuarioActualizacion(user.getId());
        terceroDB.setFechaActualizacion(LocalDateTime.now());
        terceroDB = repositoryTercero.save(terceroDB);
        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.UPDATE)
                .data(terceroDB)
                .build();

        return ResponseEntity.ok(resp);

    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosLaboral(StepDatosLaboralDto step, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();
        solicitudDB.setStepFormulario(3);
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        repositorySolicitud.save(solicitudDB);

        solicitudDB.setEgreso(Double.valueOf(step.getEgreso()));
        solicitudDB.setIngreso(Double.valueOf(step.getIngreso()));

        repositorySolicitud.save(solicitudDB);

        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if (optionalTercero.isEmpty()) {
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
        terceroDB.setValorPension(Double.valueOf(step.getValorPension()));
        terceroDB.setMotivoPension(step.getMotivoPensionado());
        terceroDB.setValorActividad(Double.valueOf(step.getValorActividad()));
        terceroDB.setDescripcionActividadEconomica(step.getDescipcionActividadEconomica());
        terceroDB.setUsuarioActualizacion(user.getId());
        terceroDB.setFechaActualizacion(LocalDateTime.now());
        terceroDB = repositoryTercero.save(terceroDB);
        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.UPDATE)
                .data(terceroDB)
                .build();

        return ResponseEntity.ok(resp);

    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosCredito(StepDatosCreditoDto step, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();
        solicitudDB.setStepFormulario(6);

        Optional<Simulacion> opSimulacion = simulacionRepository.findById(solicitudDB.getNroSimuacion());
        if(!opSimulacion.isPresent()) {
            solicitudDB.setPlazo(step.getPlazo());
            solicitudDB.setValorSolicitado(Double.valueOf(step.getMonto()));
            solicitudDB.setMonto(Double.valueOf(step.getMonto()));
            solicitudDB.setValorCuota(Double.valueOf(step.getCuotaMensual()));
        }
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        solicitudDB = repositorySolicitud.save(solicitudDB);

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(solicitudDB)
                .build();

        return ResponseEntity.ok(resp);

    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosDesembolso(StepDatosDesembolsoDto step, JwtUsuario user) {
        RespuestasDto response;
        if (step.getSimulacion().equals("SF")) {
            if (step.getTipoFormula() == null) {
                return ResponseEntity.ok(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("tipo de formula no valido")
                        .build());
            }
            if (step.getTipoFormula().isEmpty()) {
                return ResponseEntity.ok(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("tipo de formula no debe estar vacio")
                        .build());
            }
        }
        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud solicitudDB = optionalSolicitud.get();

        solicitudDB.setStepFormulario(7);
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        solicitudDB.setDiaDePago(step.getDiaDePago());
        solicitudDB.setTipoSimulacion(step.getSimulacion());
        solicitudDB.setTipoFormula(step.getTipoFormula());
        repositorySolicitud.save(solicitudDB);

        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if (optionalTercero.isEmpty()) {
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
        terceroDB.setEntidadBancariaId(Long.valueOf(step.getBilleteraMovil()));
        terceroDB.setUsuarioActualizacion(user.getId());
        terceroDB.setFechaActualizacion(LocalDateTime.now());
        repositoryTercero.save(terceroDB);

        ResponseEntity<RespuestasDto> responsePlan = planPagoService.generador(DatosPlanPagoDto.builder()
                .lineaNegocio(solicitudDB.getLineaNegocio().getId())
                .numeroSolicitud(step.getNumeroSolicitud())
                .simulacion(step.getSimulacion())
                .monto(solicitudDB.getMonto())
                .plazo(solicitudDB.getPlazo())
                .tipoFormula(step.getTipoFormula())
                .diaDePago(step.getDiaDePago()).build(), user);
        enviarCorreoDesembolsado(user, responsePlan);
        return responsePlan;
    }

    private void enviarCorreoDesembolsado(JwtUsuario user, ResponseEntity<RespuestasDto> responsePlan) {
        if(responsePlan.getStatusCode()==HttpStatus.OK){
           /* MensajeDto mensajeDto = MensajeDto.builder()
                    .asunto("Credito en estado desembolsado")
                    .correo("e.getCorreoElectronico()")
                    .html(true)
                    .text(Constants.PLANTILLA.DESEMBOLSADO)
                    .intentos(2)
                    .adjunto(false).estado(Constants.EstadoEnvio.PENDIENTE).build();
            mensajeService.enviarMensaje(user,mensajeDto);*/
        }
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosFormaDePago(StepDatosFormaDePagoDto step, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();
        solicitudDB.setStepFormulario(8);
        solicitudDB.setEstadoCredito(Constants.EstadoCredito.PENDIENTE_DESEMBOLSO);//Documento Requeridos
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        repositorySolicitud.save(solicitudDB);

        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDB.getNumeroCredito())
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if (optionalTercero.isEmpty()) {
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
        terceroDB.setUsuarioActualizacion(user.getId());
        terceroDB.setFechaActualizacion(LocalDateTime.now());

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryTercero.save(terceroDB))
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosReferencia(StepDatosReferenciaDto step, Optional<Long> optionalId, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(step.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud solicitudDB = optionalSolicitud.get();
        solicitudDB.setStepFormulario(5);
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        repositorySolicitud.save(solicitudDB);

        Referencia referenciaDB;
        if (optionalId.isEmpty()) {
            referenciaDB = Referencia.builder()
                    .numeroSolicitud(solicitudDB.getNumeroCredito())
                    .tipoTercero(step.getTipoTercero())
                    .identificacion(solicitudDB.getIdentificacion())
                    .primerNombre(step.getPrimerNombre())
                    .segundoNombre(step.getSegundoNombre())
                    .primerApellido(step.getPrimerApellido())
                    .segundoApellido(step.getSegundoApellido())
                    .celular(step.getCelular())
                    .tipoReferencia(step.getTipoReferencia())
                    .parentesco(step.getParentesco())
                    .email(step.getCorreoReferencia())
                    .estado(Constants.EstadoReg.REG_ACTIVO)
                    .usuarioCreacion(user.getId())
                    .fechaCreacion(LocalDateTime.now())
                    .build();
        } else {
            var optionalDB = repositoryReferencia
                    .findByNumeroSolicitudAndIdRerefencia(solicitudDB.getNumeroCredito(),
                            optionalId.get());

            if (optionalDB.isEmpty()) {
                response = RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("No se encontro la referencia.")
                        .build();
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
            referenciaDB = optionalDB.get();
            referenciaDB.setTipoTercero(step.getTipoTercero());
            referenciaDB.setPrimerNombre(step.getPrimerNombre());
            referenciaDB.setSegundoNombre(step.getSegundoNombre());
            referenciaDB.setPrimerApellido(step.getPrimerApellido());
            referenciaDB.setSegundoApellido(step.getSegundoApellido());
            referenciaDB.setCelular(step.getCelular());
            referenciaDB.setTipoReferencia(step.getTipoReferencia());
            referenciaDB.setParentesco(step.getParentesco());
            referenciaDB.setEmail(step.getCorreoReferencia());
            referenciaDB.setUsuarioActualizacion(user.getId());
            referenciaDB.setFechaActualizacion(LocalDateTime.now());

        }
        repositoryReferencia.save(referenciaDB);


        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryReferencia.findByNumeroSolicitudAndEstado(solicitudDB.getNumeroCredito(), "A"))
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> getReferencia(Long numeroCredito) {
        RespuestasDto response;
        Optional<List<Referencia>> optionalReferencia = repositoryReferencia.findByNumeroSolicitudAndEstado(numeroCredito, Constants.EstadoReg.REG_ACTIVO);
        List<StepDatosReferenciaDto> listReferencia = new ArrayList<>();
        optionalReferencia.ifPresent(referencias -> referencias.forEach((e) -> {
            Optional<Generica> generic = genericaRepository.findByTableAndCode(Constants.Generic.TABLE_TIPO_REFERENCIA, e.getTipoReferencia());
            Generica genericaDB = new Generica();
            if (generic.isPresent()) {
                genericaDB = generic.get();
            }

            listReferencia.add(StepDatosReferenciaDto.builder()
                    .numeroSolicitud(numeroCredito)
                    .tipoTercero(e.getTipoTercero())
                    .idReferencia(e.getIdRerefencia())
                    .celular(e.getCelular())
                    .correoReferencia(e.getEmail())
                    .primerNombre(e.getPrimerNombre())
                    .segundoNombre(e.getSegundoNombre())
                    .primerApellido(e.getPrimerApellido())
                    .segundoApellido(e.getSegundoApellido())
                    .parentesco(e.getParentesco())
                    .tipoReferencia(e.getTipoReferencia())
                    .nombreTipoReferencia(genericaDB.getDescripcion())
                    .colorTipoReferencia(genericaDB.getData())
                    .build());
        }));

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listReferencia)
                .build();

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getReferenciaTipo(Long numeroCredito, String tipo) {
        RespuestasDto response;
        Optional<List<Referencia>> optionalReferencia = repositoryReferencia
                .findByNumeroSolicitudAndTipoTerceroAndEstado(numeroCredito, tipo, Constants.EstadoReg.REG_ACTIVO);
        List<StepDatosReferenciaDto> listReferencia = new ArrayList<>();
        optionalReferencia.ifPresent(referencias -> referencias.forEach((e) -> {

            Optional<Generica> generic = genericaRepository.findByTableAndCode(Constants.Generic.TABLE_TIPO_REFERENCIA, e.getTipoReferencia());
            Generica genericaDB = new Generica();
            if (generic.isPresent()) {
                genericaDB = generic.get();
            }

            listReferencia.add(StepDatosReferenciaDto.builder()
                    .numeroSolicitud(numeroCredito)
                    .tipoTercero(e.getTipoTercero())
                    .idReferencia(e.getIdRerefencia())
                    .celular(e.getCelular())
                    .correoReferencia(e.getEmail())
                    .primerNombre(e.getPrimerNombre())
                    .segundoNombre(e.getSegundoNombre())
                    .primerApellido(e.getPrimerApellido())
                    .segundoApellido(e.getSegundoApellido())
                    .parentesco(e.getParentesco())
                    .tipoReferencia(e.getTipoReferencia())
                    .nombreTipoReferencia(genericaDB.getDescripcion())
                    .colorTipoReferencia(genericaDB.getData())
                    .build());
        }));

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listReferencia)
                .build();

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> anularReferencia(Long numeroCredito, Long idReferencia, JwtUsuario user) {
        RespuestasDto response;
        var optional = repositoryReferencia.findByNumeroSolicitudAndIdRerefencia(numeroCredito, idReferencia);

        if (optional.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontro la referencia")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Referencia referenciaDB = optional.get();
        referenciaDB.setEstado(Constants.EstadoReg.REG_INACTIVO);
        referenciaDB.setUsuarioActualizacion(user.getId());
        referenciaDB.setFechaActualizacion(LocalDateTime.now());
        repositoryReferencia.save(referenciaDB);

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(repositoryReferencia.findByNumeroSolicitudAndEstado(numeroCredito, Constants.EstadoReg.REG_ACTIVO))
                .build();

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> eliminarReferencia(Long numeroCredito, Long idReferencia, JwtUsuario user) {
        RespuestasDto response;
        var optional = repositoryReferencia.findByNumeroSolicitudAndIdRerefencia(numeroCredito, idReferencia);

        if (optional.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontro la referencia")
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        Referencia referenciaDB = optional.get();
        repositoryReferencia.delete(referenciaDB);

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("Registro eliminado exitosamente.")
                .build();

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getInfoStepsForm(Long numeroCredito) {
        RespuestasDto response;
        StepDatosBasicoDto datosBasicoDto;
        StepDatosContactoDto datosContactoDto;
        StepDatosLaboralDto datosLaboralDto;
        List<StepDatosReferenciaDto> datosReferenciaDto = new ArrayList<>();
        StepDatosCreditoDto datosCreditoDto;
        StepDatosDesembolsoDto datosDesembolsoDto;
        StepDatosFormaDePagoDto datosFormaDePagoDto;
        StepDatosCodeudorDto stepDatosCodeudorDto = null;

        var optionalSolicitud = repositorySolicitud.findById(numeroCredito);

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();

        Optional<Cliente> optionalCliente = repositoryCliente.findById(solicitudDB.getIdentificacion());

        if (optionalCliente.isPresent()) {
            Cliente clienteDB = optionalCliente.get();
            datosBasicoDto = StepDatosBasicoDto.builder()
                    .primerNombre(clienteDB.getPrimerNombre())
                    .segundoNombre(clienteDB.getSegundoNombre())
                    .primerApellido(clienteDB.getPrimerApellido())
                    .segundoApellido(clienteDB.getSegundoApellido())
                    .fechaNacimiento(clienteDB.getFechaNacimiento().toString())
                    .fechaExpedicion(clienteDB.getFechaExpedicion().toString())
                    .departamentoNacimiento(clienteDB.getDepartamentoNacimiento())
                    .ciudadNacimiento(clienteDB.getCiudadNacimiento())
                    .departamentoExpedicion(clienteDB.getDepartamentoExpedicion())
                    .ciudadExpedicion(clienteDB.getCiudadExpedicion())
                    .identificacion(clienteDB.getIdentificacion())
                    .build();
        } else {
            datosBasicoDto = new StepDatosBasicoDto();
        }

        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(numeroCredito)
                .identificacion(solicitudDB.getIdentificacion())
                .tipo("T")
                .build());

        if (optionalTercero.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Tercero terceroDB = optionalTercero.get();

        datosContactoDto = StepDatosContactoDto.builder()
                .numeroSolicitud(numeroCredito)
                .correoContacto(terceroDB.getCorreoContacto())
                .celularContacto(terceroDB.getCelularContacto())
                .telefonoContacto(terceroDB.getTelefonoContacto())
                .dptoResidenciaContacto(terceroDB.getDptoContacto())
                .ciudadResidenciaContacto(terceroDB.getCiudadContacto())
                .barrioResidenciaContacto(terceroDB.getBarrioContacto())
                .direccionResidenciaContacto(terceroDB.getDireccionContacto())
                .build();

        datosLaboralDto = StepDatosLaboralDto.builder()
                .numeroSolicitud(numeroCredito)
                .actividadEconomica(terceroDB.getActividadEconomica())
                .empresa(terceroDB.getEmpresa())
                .tipoContrato(terceroDB.getTipoContrato())
                .cargo(terceroDB.getCargo())
                .salario(terceroDB.getSalario().intValue())
                .valorPension(terceroDB.getValorPension().intValue())
                .motivoPensionado(terceroDB.getMotivoPension())
                .valorActividad(terceroDB.getValorActividad().intValue())
                .descipcionActividadEconomica(terceroDB.getDescripcionActividadEconomica())
                .ingreso(solicitudDB.getIngreso().intValue())
                .egreso(solicitudDB.getEgreso().intValue())
                .build();

        var optionalReferencia = repositoryReferencia
                .findByNumeroSolicitudAndEstado(numeroCredito, Constants.EstadoReg.REG_ACTIVO);

        optionalReferencia.ifPresent(referencias -> referencias.forEach((e) ->
                datosReferenciaDto.add(StepDatosReferenciaDto.builder()
                        .numeroSolicitud(numeroCredito)
                        .primerNombre(e.getPrimerNombre())
                        .segundoNombre(e.getSegundoNombre())
                        .primerApellido(e.getPrimerApellido())
                        .segundoApellido(e.getSegundoApellido())
                        .celular(e.getCelular())
                        .correoReferencia(e.getEmail())
                        .tipoReferencia(e.getTipoReferencia())
                        .parentesco(e.getParentesco())
                        .build())));


        datosCreditoDto = StepDatosCreditoDto.builder()
                .numeroSolicitud(numeroCredito)
                .plazo(solicitudDB.getPlazo())
                .monto(solicitudDB.getValorSolicitado().intValue())
                .cuotaMensual(solicitudDB.getValorCuota().intValue())
                .build();

        datosDesembolsoDto = StepDatosDesembolsoDto.builder()
                .numeroSolicitud(numeroCredito)
                .tipoDesembolso(terceroDB.getTipoDesembolso())
                .tipoCuenta(terceroDB.getTipoCuenta())
                .numeroCuenta(terceroDB.getNumeroCuenta())
                .tipoFormula(solicitudDB.getTipoFormula())
                .diaDePago(solicitudDB.getDiaDePago())
                .billeteraMovil(terceroDB.getBilleteraMovil())
                .entidadBancaria(terceroDB.getBilleteraMovil())
                .build();

        datosFormaDePagoDto = StepDatosFormaDePagoDto.builder()
                .numeroSolicitud(numeroCredito)
                .tipoCuota(terceroDB.getTipoCuota())
                .tarjetaEmbargada(terceroDB.getTarjetaEmbargada())
                .claveTarjeta(terceroDB.getClaveTarjeta())
                .build();

        var optionalCodeudor = repositoryTercero.findByCodedudor(numeroCredito);

        if (optionalCodeudor.isPresent() && optionalCodeudor.get().size()> 0) {
            Tercero codeudorDB = optionalCodeudor.get().get(0);

            Optional<Cliente> optionalClienteCod = repositoryCliente.findById(codeudorDB.getIdentificacion());
            Cliente infCodedudorDB = new Cliente();
            if (optionalClienteCod.isPresent()) {
                infCodedudorDB = optionalClienteCod.get();
            }

            stepDatosCodeudorDto = StepDatosCodeudorDto.builder()
                    .identificacion(codeudorDB.getIdentificacion())
                    .correoContacto(codeudorDB.getCorreoContacto())
                    .celularContacto(codeudorDB.getCelularContacto())
                    .telefonoContacto(codeudorDB.getTelefonoContacto())
                    .dptoResidenciaContacto(codeudorDB.getDptoContacto())
                    .ciudadResidenciaContacto(codeudorDB.getCiudadContacto())
                    .barrioResidenciaContacto(codeudorDB.getBarrioContacto())
                    .direccionResidenciaContacto(codeudorDB.getDireccionContacto())
                    .actividadEconomica(codeudorDB.getActividadEconomica())
                    .empresa(codeudorDB.getEmpresa())
                    .tipoContrato(codeudorDB.getTipoContrato())
                    .cargo(codeudorDB.getCargo())
                    .salario(codeudorDB.getSalario().intValue())
                    .descipcionActividadEconomica(codeudorDB.getDescripcionActividadEconomica())
                    .primerNombre(infCodedudorDB.getPrimerNombre())
                    .segundoNombre(infCodedudorDB.getSegundoNombre())
                    .primerApellido(infCodedudorDB.getPrimerApellido())
                    .segundoApellido(infCodedudorDB.getSegundoApellido())
                    .fechaNacimiento(infCodedudorDB.getFechaNacimiento().toString())
                    .fechaExpedicion(infCodedudorDB.getFechaExpedicion().toString())
                    .departamentoNacimiento(infCodedudorDB.getDepartamentoNacimiento())
                    .ciudadNacimiento(infCodedudorDB.getCiudadNacimiento())
                    .departamentoExpedicion(infCodedudorDB.getDepartamentoExpedicion())
                    .ciudadExpedicion(infCodedudorDB.getCiudadExpedicion())
                    .build();
        }

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(InfoStepFormDto.builder()
                        .numeroSolicitud(numeroCredito)
                        .stepFormulario(solicitudDB.getStepFormulario())
                        .stepDatosBasico(datosBasicoDto)
                        .stepDatosContacto(datosContactoDto)
                        .stepDatosLaboral(datosLaboralDto)
                        .stepDatosReferencia(datosReferenciaDto)
                        .stepDatosCredito(datosCreditoDto)
                        .stepDatosDesembolso(datosDesembolsoDto)
                        .stepDatosFormaDePago(datosFormaDePagoDto)
                        .stepDatosCodeudor(stepDatosCodeudorDto)
                        .build())
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllByCreditos() {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findByEstadoReg("A");
        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontro información.")
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        List<InfoCreditos> listaCredito = new ArrayList<>();
        if(optionalSolicitud.isPresent()){
            for (Solicitud e : optionalSolicitud.get()){
                Cliente clienteBD;
                Optional<Cliente> optional = repositoryCliente.findById(e.getIdentificacion());
                clienteBD = optional.orElseGet(Cliente::new);
                Optional<EstadoCredito> optionalEstado = estadoCreditoRepository.findById(e.getEstadoCredito());
                EstadoCredito estadoCredito = optionalEstado.orElseGet(EstadoCredito::new);

                listaCredito.add(InfoCreditos.builder()
                        .numeroSolicitud(e.getNumeroCredito())
                        .identificacion(e.getIdentificacion())
                        .nombreCompleto(clienteBD.getNombreCompleto())
                        .estadoCredito(e.getEstadoCredito())
                        .nombreEstadoCredito(estadoCredito.getNombre())
                        .plazo(e.getPlazo())
                        .valorSolicitado(e.getValorSolicitado())
                        .valorCuota(e.getValorCuota())
                        .montoAprobado(e.getMonto())
                       .lineaNegocio(LineaNegocioDto.builder()
                               .id(e.getLineaNegocio().getId())
                               .nombre(e.getLineaNegocio().getNombre())
                               .tipoFormula(e.getLineaNegocio().getTipoFormula())
                               .build())
                        .build());

            }
        }

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listaCredito)
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllByCreditosCliente(String identificacion) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud
                .findByIdentificacionAndEstadoReg(identificacion, "A");
        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontro información.")
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        List<InfoCreditos> listaCredito = new ArrayList<>();
        optionalSolicitud.ifPresent(solicituds -> solicituds.forEach((e) -> {

            Cliente clienteBD;
            Optional<Cliente> optional = repositoryCliente.findById(e.getIdentificacion());
            clienteBD = optional.orElseGet(Cliente::new);

            Optional<EstadoCredito> optionalEstado = estadoCreditoRepository.findById(e.getEstadoCredito());
            EstadoCredito estadoCredito = optionalEstado.orElseGet(EstadoCredito::new);

            listaCredito.add(InfoCreditos.builder()
                    .numeroSolicitud(e.getNumeroCredito())
                    .identificacion(e.getIdentificacion())
                    .nombreCompleto(clienteBD.getNombreCompleto())
                    .estadoCredito(e.getEstadoCredito())
                    .nombreEstadoCredito(estadoCredito.getNombre())
                    .plazo(e.getPlazo())
                    .valorSolicitado(e.getValorSolicitado())
                    .valorCuota(e.getValorCuota())
                    .montoAprobado(e.getMonto())
                    .build());

        }));

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listaCredito)
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllByCreditosPendienteDeseembolso() {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findByEstadoRegAndEstadoCredito(Constants.EstadoReg.REG_ACTIVO, "PD");

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg("No se encontro información.")
                    .build();

            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        List<InfoCreditos> listaCredito = new ArrayList<>();
        optionalSolicitud.ifPresent(solicituds -> solicituds.forEach((e) -> {

            Cliente clienteBD;
            Optional<Cliente> optional = repositoryCliente.findById(e.getIdentificacion());
            clienteBD = optional.orElseGet(Cliente::new);

            var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                    .numerCredito(e.getNumeroCredito())
                    .identificacion(e.getIdentificacion())
                    .tipo("T")
                    .build());

            Tercero terceroDB = optionalTercero.orElseGet(Tercero::new);

            InfoCreditos info = InfoCreditos.builder()
                    .numeroSolicitud(e.getNumeroCredito())
                    .identificacion(e.getIdentificacion())
                    .nombreCompleto(clienteBD.getNombreCompleto())
                    .estadoCredito(e.getEstadoCredito())
                    .plazo(e.getPlazo())
                    .valorSolicitado(e.getValorSolicitado())
                    .valorCuota(e.getValorCuota())
                    .montoAprobado(e.getMonto())
                    .tipoDesembolso(terceroDB.getTipoDesembolso())
                    .tipoCuenta(terceroDB.getTipoCuenta())
                    .tipoFormula(e.getTipoFormula())
                    .numeroCuenta(terceroDB.getNumeroCuenta())
                    .diaDePago(Integer.valueOf(e.getDiaDePago()))
                    .billeteraMovil(terceroDB.getBilleteraMovil())
                    .entidadBancaria(terceroDB.getBilleteraMovil())
                    .simulacion(e.getTipoSimulacion())
                    .build();
            listaCredito.add(info);

        }));

        RespuestasDto resp = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listaCredito)
                .build();

        return ResponseEntity.ok(resp);
    }

    @Override
    public ResponseEntity<RespuestasDto> terminarProcesoForm(Long numeroCredito, JwtUsuario user) {
        RespuestasDto response;
        var optionalSolicitud = repositorySolicitud.findById(numeroCredito);

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        Solicitud solicitudDB = optionalSolicitud.get();
        solicitudDB.setStepFormulario(7);
        solicitudDB.setEstadoCredito(Constants.EstadoCredito.PENDIENTE_DESEMBOLSO);//pendiente desembolso
        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        solicitudDB = repositorySolicitud.save(solicitudDB);

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.PROCESS_FINISHED)
                .data(solicitudDB)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    @Transactional
    public ResponseEntity<RespuestasDto> desembolso(InfoCreditos creditos, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(creditos.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(creditos.getNumeroSolicitud())
                .identificacion(creditos.getIdentificacion())
                .tipo("T")
                .build());

        if (optionalTercero.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro el tercero para la solicitud ingresada")
                    .build();

            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud solicitudDB = optionalSolicitud.get();
        Tercero terceroDB = optionalTercero.get();

        if (validarModificacion(solicitudDB, terceroDB, creditos)) {
            solicitudDB.setDiaDePago(creditos.getDiaDePago());
            solicitudDB.setMonto(Double.valueOf(creditos.getMontoAprobado()));
            solicitudDB.setPlazo(creditos.getPlazo());
            solicitudDB.setTipoFormula(creditos.getTipoFormula());

            planPagoService.anularPlanDePago(solicitudDB.getNumeroCredito(), user);

            planPagoService.generador(DatosPlanPagoDto.builder()
                    .lineaNegocio(solicitudDB.getLineaNegocio().getId())
                    .numeroSolicitud(solicitudDB.getNumeroCredito())
                    .simulacion(solicitudDB.getTipoSimulacion())
                    .monto(solicitudDB.getMonto())
                    .plazo(solicitudDB.getPlazo())
                    .tipoFormula(solicitudDB.getTipoFormula())
                    .diaDePago(Integer.valueOf(solicitudDB.getDiaDePago())).build(), user);
        }

        solicitudDB.setUsuarioActualizacion(user.getId());
        solicitudDB.setFechaActualizacion(LocalDateTime.now());
        solicitudDB.setEstadoCredito(Constants.EstadoCredito.DESEMBOLSADO);

        if("F3".equals(solicitudDB.getTipoFormula())) {
            InterfazIntegracion interfazCuenta = integracionService.getCuenta();
            CausacionCredito causacionDB = new CausacionCredito();
            causacionDB.setNroCredito(solicitudDB.getNumeroCredito());
            causacionDB.setTipoProceso("CP");
            causacionDB.setEnviado("N");
            causacionDB.setValorCredito(0);
            causacionDB.setValorDebito(solicitudDB.getMonto());
            causacionDB.setCuentaContable(interfazCuenta.getPrestamoCuentaDebito());
            integracionService.saveInfoIntegracion(causacionDB,user);
            interfazCuenta = integracionService.getCuenta();
            causacionDB = new CausacionCredito();
            causacionDB.setNroCredito(solicitudDB.getNumeroCredito());
            causacionDB.setTipoProceso("CP");
            causacionDB.setEnviado("N");
            causacionDB.setValorCredito(solicitudDB.getMonto());
            causacionDB.setValorDebito(0);
            causacionDB.setCuentaContable(interfazCuenta.getPrestamoCuentaCredito());
            integracionService.saveInfoIntegracion(causacionDB,user);

        }

        repositorySolicitud.save(solicitudDB);

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg("Credido desembolsado")
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllCreditosExcel() {
        RespuestasDto response;
        List<ICreditExcel> creditExcelList = creditExcelRepository.obtenerCreditosExcel();

        if (creditExcelList.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(creditExcelList)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> abonoExcel(DatosAbonoExcel creditos, JwtUsuario user) {
        RespuestasDto response;
        Optional<CreditExcel> opCredito = creditExcelRepository.findById(creditos.getNumeroSolicitud());

        if (opCredito.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        CreditExcel creditExcel = opCredito.get();
        Double valorAbono = creditExcel.getValorAbono() + creditos.getValorAbono();
        Double valorSaldo = creditExcel.getValorTotal() - valorAbono;
        creditExcel.setValorAbono(valorAbono);
        creditExcel.setValorSaldo(valorSaldo);
        creditExcel.setObservacion(creditExcel.getObservacion() + " - " + creditos.getObservacion());

        creditExcelRepository.save(creditExcel);


        HistoricoAbonoExcel historicoAbonoExcel = new HistoricoAbonoExcel();
        historicoAbonoExcel.setNumeroCredito(creditos.getNumeroSolicitud());
        historicoAbonoExcel.setValorTotal(creditExcel.getValorTotal());
        historicoAbonoExcel.setValorAbono(creditos.getValorAbono());
        historicoAbonoExcel.setValorTotalAbono(valorAbono);
        historicoAbonoExcel.setValorTotalAbono(creditExcel.getValorSaldo());
        historicoAbonoExcel.setValorTotalAbono(valorSaldo);
        historicoAbonoExcel.setObservacion(creditos.getObservacion());
        historicoAbonoExcelRepository.save(historicoAbonoExcel);


        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.PROCESS_FINISHED)
                .data(historicoAbonoExcel)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getHistoricoAbonosByCredito(Long numeroCredito, JwtUsuario user) {
        RespuestasDto response;
        Optional<List<HistoricoAbonoExcel>> opHist = historicoAbonoExcelRepository.findByNumeroCredito(numeroCredito);

        if (opHist.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(opHist.get())
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> cambioEstadoCredito(CambioEstadoCreditoDto request, JwtUsuario user) {
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(request.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        Solicitud credito = optionalSolicitud.get();
        credito.setEstadoCredito(request.getEstadoCredito());
        credito.setMotivoRechazo(request.getMotivoRechazo());
        repositorySolicitud.save(credito);

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.PROCESS_FINISHED)
                .data(credito)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> stepDatosCodeudor(StepDatosCodeudorDto request, JwtUsuario user) {
        Solicitud solicitudDb;
        Tercero tercero;
        RespuestasDto response;

        var optionalSolicitud = repositorySolicitud.findById(request.getNumeroSolicitud());

        if (optionalSolicitud.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro la solicitud ingresada")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        }
        solicitudDb = optionalSolicitud.get();


        // datos basico codeudor
        Cliente clienteBD;
        Optional<Cliente> optional = repositoryCliente.findById(request.getIdentificacion());
        if (optional.isPresent()) {
            clienteBD = optional.get();
            clienteBD.setNombreCompleto(request.getPrimerNombre() + " " +
                    (request.getSegundoNombre() != null ? request.getSegundoNombre() : "") + " " +
                    request.getPrimerApellido() + " " +
                    (request.getSegundoApellido() != null ? request.getSegundoApellido() : ""));
            clienteBD.setPrimerNombre(request.getPrimerNombre());
            clienteBD.setSegundoNombre(request.getSegundoNombre() != null ? request.getSegundoNombre() : "");
            clienteBD.setPrimerApellido(request.getPrimerApellido());
            clienteBD.setSegundoApellido(request.getSegundoApellido() != null ? request.getSegundoApellido() : "");
            clienteBD.setFechaNacimiento(Timestamp.valueOf(request.getFechaNacimiento()));
            clienteBD.setDepartamentoNacimiento(request.getDepartamentoNacimiento());
            clienteBD.setCiudadNacimiento(request.getCiudadNacimiento());
            clienteBD.setFechaExpedicion(Timestamp.valueOf(request.getFechaExpedicion()));
            clienteBD.setDepartamentoExpedicion(request.getDepartamentoExpedicion());
            clienteBD.setCiudadExpedicion(request.getCiudadExpedicion());
            clienteBD.setUsuarioActualizacion(user.getId());
            clienteBD.setFechaActualizacion(LocalDateTime.now());
        } else {
            clienteBD = Cliente.builder()
                    .identificacion(request.getIdentificacion())
                    .tipoDocumento("CC")
                    .primerNombre(request.getPrimerNombre())
                    .segundoNombre(request.getSegundoNombre() != null ? request.getSegundoNombre() : "")
                    .primerApellido(request.getPrimerApellido())
                    .segundoApellido(request.getSegundoApellido() != null ? request.getSegundoApellido() : "")
                    .nombreCompleto(request.getPrimerNombre() + " " +
                            (request.getSegundoNombre() != null ? request.getSegundoNombre() : "") + " " +
                            request.getPrimerApellido() + " " +
                            (request.getSegundoApellido() != null ? request.getSegundoApellido() : ""))
                    .fechaNacimiento(Timestamp.valueOf(request.getFechaNacimiento()))
                    .departamentoNacimiento(request.getDepartamentoNacimiento())
                    .ciudadNacimiento(request.getCiudadNacimiento())
                    .fechaExpedicion(Timestamp.valueOf(request.getFechaExpedicion()))
                    .departamentoExpedicion(request.getDepartamentoExpedicion())
                    .ciudadExpedicion(request.getCiudadExpedicion())
                    .fechaCreacion(LocalDateTime.now())
                    .usuarioCreacion(user.getId())
                    .build();
        }

        repositoryCliente.save(clienteBD);

        // datos tercero
        var optionalTercero = repositoryTercero.findById(TerceroId.builder()
                .numerCredito(solicitudDb.getNumeroCredito())
                .identificacion(request.getIdentificacion())
                .tipo("C")
                .build());

        if (optionalTercero.isEmpty()) {

            tercero = new Tercero();
            tercero.setNumerCredito(solicitudDb.getNumeroCredito());
            tercero.setIdentificacion(request.getIdentificacion());
            tercero.setTipo("C");
            tercero.setUsuarioCreacion(user.getId());
            tercero.setFechaCreacion(LocalDateTime.now());
        } else {
            tercero = optionalTercero.get();
        }

        tercero.setCorreoContacto(request.getCorreoContacto());
        tercero.setCelularContacto(request.getCelularContacto());
        tercero.setTelefonoContacto(request.getTelefonoContacto());
        tercero.setDptoContacto(request.getDptoResidenciaContacto());
        tercero.setCiudadContacto(request.getCiudadResidenciaContacto());
        tercero.setBarrioContacto(request.getBarrioResidenciaContacto());
        tercero.setDireccionContacto(request.getDireccionResidenciaContacto());
        tercero.setUsuarioActualizacion(user.getId());
        tercero.setFechaActualizacion(LocalDateTime.now());

        tercero.setActividadEconomica(request.getActividadEconomica());
        tercero.setEmpresa(request.getEmpresa());
        tercero.setTipoContrato(request.getTipoContrato());
        tercero.setCargo(request.getCargo());
        tercero.setSalario(Double.valueOf(request.getSalario()));
        tercero.setDescripcionActividadEconomica(request.getDescipcionActividadEconomica());
        tercero.setUsuarioActualizacion(user.getId());
        tercero.setFechaActualizacion(LocalDateTime.now());

        repositoryTercero.save(tercero);

        response = RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(solicitudDb)
                .build();

        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<RespuestasDto> flujoSgtStep(Long linea, Long stepActual, JwtUsuario user) {
        Optional<Usuario> opUser = usuarioRepository.findById(user.getId());
        if (opUser.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("No se encontro información ingresada del usuario logeado")
                            .build());
        }
        Usuario usuario = opUser.get();
        if (!Constants.TipoUsuario.EMPLEADO.equals(usuario.getTipoUsuario())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("El tipo de usuario no esta autorizado para continuar con este proceso.")
                            .build());
        }
        Optional<LineaNegocio> opLinea = lineaNegocioRepository.findById(linea);
        if (opLinea.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("No se encontro informacion de la linea de negocio.")
                            .build());
        }
        Optional<IStepStgAnt> rolStep = stepLineaNegocioRepository
                .findByRolFlujoCompletoAndStepCreditoAndEstado(
                        opLinea.get().getId()
                        , stepActual);

        if (rolStep.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("La linea de negocio no tiene configurado los steps del flujo.")
                            .build());
        }
        return ResponseEntity.ok(RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(rolStep.get())
                .build());
    }

    @Override
    public ResponseEntity<RespuestasDto> flujoSteps(Long linea, JwtUsuario user) {

        Optional<LineaNegocio> opLinea = lineaNegocioRepository.findById(linea);
        if (opLinea.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("No se enc ontro informacion de la linea de negocio.")
                            .build());
        }
        Optional<List<StepLineaNegocio>> opSteps = stepLineaNegocioRepository.findByLineaNegocio(opLinea.get());
        if (opSteps.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("No se encontro informacion steps de la linea de negocio.")
                            .build());

        }
        List<StepsDto> listSteps = opSteps.get().stream().map(e -> StepsDto.builder()
                .title(e.getStepCredito().getNombre())
                .subtitle(e.getStepCredito().getSubTitulo())
                .order(e.getOrden())
                .build()).toList();

        return ResponseEntity.ok(RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listSteps)
                .build());
    }

    @Override
    public ResponseEntity<RespuestasDto> cardsEstado(Long linea, JwtUsuario user) {

        Optional<List<Generica>> opEstados = genericaRepository.findByTable(Constants.Generic.TABLE_CARDS_ESTADOS);
        if(opEstados.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted(" de las cards de estados."))
                            .build());
        }
        Optional<List<Solicitud>> opSolicitud = repositorySolicitud.
                findByEstadoReg(Constants.EstadoReg.REG_ACTIVO);
        List<CardsEstados> listaCards = new ArrayList<>();
        Integer cantidaSolicitud =0;
        Double totalSolicitud =0.0;
        for(Generica genericaDB : opEstados.get()){
            cantidaSolicitud = 0;
            totalSolicitud = 0.0;
            List<Solicitud> listaSolicitud;
            if(genericaDB.getData().contains(",")) {
                List<String> listEst = Arrays.stream(genericaDB.getData().split(",")).toList();
                for(String itemEstado : listEst){
                    listaSolicitud = opSolicitud.get()
                            .stream().filter(filter ->
                                    filter.getEstadoCredito().equals(itemEstado)).toList();

                    for (Solicitud sol : listaSolicitud) {
                        cantidaSolicitud ++;
                        totalSolicitud += sol.getMonto();
                    }
                }

            }else{
                listaSolicitud = opSolicitud.get()
                        .stream().filter(filter ->
                                filter.getEstadoCredito().equals(genericaDB.getData())).toList();
                for (Solicitud sol : listaSolicitud) {
                    cantidaSolicitud ++;
                    totalSolicitud += sol.getMonto();
                }
            }

            listaCards.add(CardsEstados.builder()
                            .codigo(genericaDB.getCode())
                            .nombre(genericaDB.getDescripcion())
                            .cantidadCredito(cantidaSolicitud)
                            .totalCredito(totalSolicitud)
                    .build());
        }
        return ResponseEntity.ok(RespuestasDto.builder()
                .status(HttpStatus.OK.value())
                .msg("OK")
                .data(listaCards)
                .build());
    }

    @Override
    public ResponseEntity<RespuestasDto> creditoGo(DatosCreditoGoDto creditoGoDto, JwtUsuario user) {

        ingresarClienteGoDB(creditoGoDto,user);

        Solicitud solicitudDB = new Solicitud();
        solicitudDB.setPeriodo(creditoGoDto.getPeriodo());
        solicitudDB.setIdentificacion(creditoGoDto.getIdentificacion());
        solicitudDB.setLineaNegocio(LineaNegocio.builder().id(creditoGoDto.getLineaNegocio()).build());
        solicitudDB.setUsuarioCreacion(user.getId());
        solicitudDB.setPlazo(creditoGoDto.getPlazo());
        solicitudDB.setValorSolicitado(Double.valueOf(creditoGoDto.getMonto()));
        solicitudDB.setMonto(Double.valueOf(creditoGoDto.getMonto()));
        solicitudDB.setTipoFormula(creditoGoDto.getTipoFormula());
        solicitudDB.setDiaDePago(creditoGoDto.getDiaDePago());
        solicitudDB.setTipoSimulacion("SF");
        solicitudDB.setUsuarioCreacion(user.getId());
        solicitudDB.setEstadoCredito(Constants.EstadoCredito.DESEMBOLSADO);
        solicitudDB.setFechaCreacion(LocalDateTime.now());

        solicitudDB = repositorySolicitud.save(solicitudDB);


        Tercero terceroDB = new Tercero();

        terceroDB.setNumerCredito(solicitudDB.getNumeroCredito());
        terceroDB.setIdentificacion(creditoGoDto.getIdentificacion());
        terceroDB.setTipo("T");
        terceroDB.setUsuarioCreacion(user.getId());
        terceroDB.setFechaCreacion(LocalDateTime.now());


        terceroDB.setTipoDesembolso(creditoGoDto.getTipoDesembolso());
        terceroDB.setTipoCuenta(creditoGoDto.getTipoCuenta());
        terceroDB.setNumeroCuenta(creditoGoDto.getNumeroCuenta());
        terceroDB.setEntidadBancariaId(creditoGoDto.getEntidadBancaria());

        terceroDB.setCorreoContacto(creditoGoDto.getCorreoContacto());
        terceroDB.setCelularContacto(creditoGoDto.getCelularContacto());
        terceroDB.setTelefonoContacto(creditoGoDto.getCelularContacto());

        terceroDB.setUsuarioActualizacion(user.getId());
        terceroDB.setFechaActualizacion(LocalDateTime.now());
        repositoryTercero.save(terceroDB);

        var ciudad =ciudadRepository.findById(creditoGoDto.getCiudadResidenciaContacto());

        if(ciudad.isPresent()) {
            terceroDB.setDptoContacto(ciudad.get().getDepartamento().getId());
            terceroDB.setCiudadContacto(creditoGoDto.getCiudadResidenciaContacto());
            terceroDB.setDireccionContacto(creditoGoDto.getDireccionResidenciaContacto());
        }

        terceroDB.setSalario(Double.valueOf(0));
        terceroDB.setUsuarioActualizacion(user.getId());
        terceroDB.setFechaActualizacion(LocalDateTime.now());
        repositoryTercero.save(terceroDB);


        return planPagoService.generador(DatosPlanPagoDto.builder()
                .lineaNegocio(solicitudDB.getLineaNegocio().getId())
                .numeroSolicitud(solicitudDB.getNumeroCredito())
                .simulacion(solicitudDB.getTipoSimulacion())
                .monto(solicitudDB.getMonto())
                .plazo(solicitudDB.getPlazo())
                .tipoFormula(creditoGoDto.getTipoFormula())
                .diaDePago(creditoGoDto.getDiaDePago()).build(), user);

    }

    private void ingresarClienteGoDB(DatosCreditoGoDto datoBasico, JwtUsuario user) {
        Cliente clienteBD;
        Optional<Cliente> optional = repositoryCliente.findById(datoBasico.getIdentificacion());
        if (optional.isPresent()) {
            clienteBD = optional.get();
            if((!"CC".equals(datoBasico.getTipoIdentificacion()))) {
                clienteBD.setNombreCompleto(datoBasico.getNombreCompleto());
            }else {

                clienteBD.setNombreCompleto(datoBasico.getPrimerNombre() + " " +
                        (datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "") + " " +
                        datoBasico.getPrimerApellido() + " " +
                        (datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : ""));
            }
            clienteBD.setPrimerNombre(datoBasico.getPrimerNombre());
            clienteBD.setSegundoNombre(datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "");
            clienteBD.setPrimerApellido(datoBasico.getPrimerApellido());
            clienteBD.setSegundoApellido(datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : "");
            clienteBD.setUsuarioActualizacion(user.getId());
            clienteBD.setFechaActualizacion(LocalDateTime.now());
        } else {
            clienteBD = Cliente.builder()
                    .identificacion(datoBasico.getIdentificacion())
                    .tipoDocumento(Objects.isNull(datoBasico.getTipoIdentificacion())?"CC": datoBasico.getTipoIdentificacion())
                    .primerNombre(datoBasico.getPrimerNombre())
                    .segundoNombre(datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "")
                    .primerApellido(datoBasico.getPrimerApellido())
                    .segundoApellido(datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : "")
                    .fechaCreacion(LocalDateTime.now())
                    .usuarioCreacion(user.getId())
                    .build();

            if((!"CC".equals(datoBasico.getTipoIdentificacion()))) {
                clienteBD.setNombreCompleto(datoBasico.getNombreCompleto());
            }else {
                clienteBD.setNombreCompleto(datoBasico.getPrimerNombre() + " " +
                        (datoBasico.getSegundoNombre() != null ? datoBasico.getSegundoNombre() : "") + " " +
                        datoBasico.getPrimerApellido() + " " +
                        (datoBasico.getSegundoApellido() != null ? datoBasico.getSegundoApellido() : ""));
            }
        }

        repositoryCliente.save(clienteBD);
    }
    private Boolean validarModificacion(Solicitud sol, Tercero terceroDB, InfoCreditos info) {
        if (!info.getMontoAprobado().equals(sol.getMonto().intValue())) {
            return true;
        }
        if (!info.getPlazo().equals(sol.getPlazo())) {
            return true;
        }
        if (!info.getTipoFormula().equals(sol.getTipoFormula())) {
            return true;
        }
        if (!info.getDiaDePago().equals(sol.getDiaDePago())) {
            return true;
        }
        return false;
    }
}
