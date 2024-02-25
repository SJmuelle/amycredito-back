package com.pkg.spring.msvc.creditos.services.credit;

import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.system.HelperMail;
import com.pkg.spring.msvc.creditos.dto.system.MensajeDto;
import com.pkg.spring.msvc.creditos.emuns.FormatoFechaEmun;
import com.pkg.spring.msvc.creditos.entity.credit.DetallePlanPago;
import com.pkg.spring.msvc.creditos.entity.credit.PlanPago;
import com.pkg.spring.msvc.creditos.entity.credit.Simulacion;
import com.pkg.spring.msvc.creditos.entity.credit.Solicitud;
import com.pkg.spring.msvc.creditos.entity.general.TipoFormula;
import com.pkg.spring.msvc.creditos.interfaces.credit.PlanPagoInterfaz;
import com.pkg.spring.msvc.creditos.interfaces.utility.MensajeInterfaz;
import com.pkg.spring.msvc.creditos.repository.credit.DetallePlanPagoRepository;
import com.pkg.spring.msvc.creditos.repository.credit.PlanPagoRepository;
import com.pkg.spring.msvc.creditos.repository.credit.SimulacionRepository;
import com.pkg.spring.msvc.creditos.repository.credit.SolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.finanza.DetalleEgresoRepository;
import com.pkg.spring.msvc.creditos.repository.general.LineaNegocioRepository;
import com.pkg.spring.msvc.creditos.repository.general.TasaEfectivaAnualRepository;
import com.pkg.spring.msvc.creditos.repository.general.TipoFormulaRepository;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import com.pkg.spring.msvc.creditos.util.general.DateUtils;
import lombok.RequiredArgsConstructor;
import org.apache.commons.math3.util.Precision;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.text.ParseException;
import java.time.LocalDateTime;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

import static com.pkg.spring.msvc.creditos.util.general.Common.getDaysDiffDate;

@Service
@RequiredArgsConstructor
public class PlanPagoService implements PlanPagoInterfaz {

    private final LineaNegocioRepository lineaNegocioRepository;
    private final TipoFormulaRepository tipoFormulaRepository;
    private final DateUtils dateUtils;
    private final DetallePlanPagoRepository detallePlanPagoRepository;
    private final PlanPagoRepository planPagoRepository;
    private final DetalleEgresoRepository detalleEgresoRepository;
    private final SolicitudRepository solicitudRepository;
    private final SimulacionRepository simulacionRepository;
    private final TasaEfectivaAnualRepository tasaEfectivaAnualRepository;
    private final MensajeInterfaz mensajeInterfaz;

    @Override
    public ResponseEntity<RespuestasDto> simulador(DatosPlanPagoDto item, JwtUsuario user) {
        return procesoPlanPago(item, false, user);
    }

    @Override
    public ResponseEntity<RespuestasDto> generador(DatosPlanPagoDto item, JwtUsuario user) {
        return procesoPlanPago(item, true, user);
    }

    @Override
    public ResponseEntity<RespuestasDto> procesoPlanPago(DatosPlanPagoDto item, Boolean guardado, JwtUsuario user) {
        RespuestasDto response;
        List<PlanPagoDto> lista;
        Simulacion simulacionDB = null;
        switch (item.getSimulacion()) {
            case "SC":
                var linea = lineaNegocioRepository.findById(item.getLineaNegocio());
                if (linea.isEmpty()) {
                    response = RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.NOT_FOUND.value())
                            .msg(Constants.Msg.NOT_FOUND_FORMAT)
                            .build();
                    return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
                }
                item.setTipoFormula(linea.get().getTipoFormula());
                break;
            case "SF":
                if (item.getTipoFormula() == null) {
                    return ResponseEntity.ok(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.NOT_FOUND.value())
                            .msg("tipo de formula no valido")
                            .build());
                }
                if (item.getTipoFormula().isEmpty()) {
                    return ResponseEntity.ok(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.NOT_FOUND.value())
                            .msg("tipo de formula no debe estar vacio")
                            .build());
                }
                break;
            default:
                return ResponseEntity.ok(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("tipo de simulacion no valido")
                        .build());
        }

        try {
            if (Objects.isNull(item.getIdSimulacion())) {
                simulacionDB = guardarSilumacion(item, user);
                item.setIdSimulacion(simulacionDB.getNumeroSimulacion());
            }
            Optional<Solicitud> optionalSolicitud = null;
            if (!Objects.isNull(item.getNumeroSolicitud()) && item.getNumeroSolicitud() > 0) {
                optionalSolicitud = solicitudRepository.findById(item.getNumeroSolicitud());

                if (optionalSolicitud.isEmpty()) {
                    response = RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.BAD_REQUEST.value())
                            .msg("No se encontro la solicitud ingresada")
                            .build();
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
                }
                optionalSolicitud.get().setNroSimuacion(item.getIdSimulacion());
                solicitudRepository.save(optionalSolicitud.get());
                getAnularPlanPago(item.getNumeroSolicitud(), user);
            }
            lista = generarPlanPago(item, user);

            if (!Objects.isNull(simulacionDB) && !Objects.isNull(item.getIdSimulacion())) {
                simulacionDB.setValorCuota(lista.get(0).getValorCuota());
                simulacionRepository.save(simulacionDB);
            }
            if (!Objects.isNull(item.getNumeroSolicitud()) && item.getNumeroSolicitud() > 0) {
                optionalSolicitud.get().setValorCuota(lista.get(0).getValorCuota());
                optionalSolicitud.get().setUsuarioActualizacion(user.getId());
                optionalSolicitud.get().setFechaActualizacion(LocalDateTime.now());
                solicitudRepository.save(optionalSolicitud.get());
            }
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(e.getMessage())
                    .build());
        } catch (ParseException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(e.getMessage())
                    .build());
        }

        if (guardado) {
            PlanPago planPagoDB = new PlanPago();
            planPagoDB.setNumeroCredito(item.getNumeroSolicitud());
            planPagoDB.setLineaNegocio(item.getLineaNegocio());
            planPagoDB.setNumeroCuotas(lista.size());
            planPagoDB.setUsuarioCreacion(user.getId());
            planPagoDB = planPagoRepository.save(planPagoDB);

            PlanPago finalPlanPagoDB = planPagoDB;
            lista.forEach((e) -> {
                DetallePlanPago plan = new DetallePlanPago();
                plan.setLineaNegocio(item.getLineaNegocio());
                plan.setNumeroCredito(item.getNumeroSolicitud());
                plan.setPlanPagoId(finalPlanPagoDB.getPlanPagoId());
                try {
                    plan.setFechaDePago(dateUtils.simpleDateFormat(Constants.FormatDate.DATE_SHORT).parse(e.getFechaDePago()));
                } catch (ParseException ex) {
                    Logger.getLogger(PlanPagoService.class.getName()).log(Level.SEVERE, null, ex);
                }
                plan.setItem(e.getItem());
                plan.setSaldoInicial(e.getSaldoInicial());
                plan.setValorInteres(e.getValorInteres());
                plan.setSaldoCapital(e.getSaldoCapital());
                plan.setCuotaManejo(e.getCuotaManejo());
                plan.setValorSeguro(e.getValorSeguro());
                plan.setValorCuota(e.getValorCuota());
                plan.setValorAbonoCuota(0.0);
                plan.setValorSaldoCuota(e.getValorCuota());
                plan.setSaldoFinal(e.getSaldoFinal());
                plan.setUsuarioCreacion(user.getId());
                plan.setFechaCreacion(LocalDateTime.now());
                detallePlanPagoRepository.save(plan);
            });
        }

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(lista).build();
        return ResponseEntity.ok(response);
    }

    private Simulacion guardarSilumacion(DatosPlanPagoDto item, JwtUsuario user) {
        Simulacion simulacion = new Simulacion();
        simulacion.setMonto(item.getMonto());
        simulacion.setPlazo(item.getPlazo());
        simulacion.setDiaDePago(item.getDiaDePago());
        simulacion.setLineaNegocio(item.getLineaNegocio());
        simulacion.setTipoFormula(item.getTipoFormula());
        simulacion.setTipoSimulacion(item.getSimulacion());
        simulacion.setUsuarioCreacion(user.getId());
        simulacion.setFechaCreacion(LocalDateTime.now());
        simulacion = simulacionRepository.save(simulacion);
        return simulacion;
    }

    @Override
    public List<PlanPagoDto> generarPlanPago(DatosPlanPagoDto item, JwtUsuario user) throws IOException, ParseException {
        List<PlanPagoDto> lista;

        var itemDB = tipoFormulaRepository.findById(item.getTipoFormula());

        if (itemDB.isEmpty()) {
            throw new IOException("No se encontro tipo Formula");
        }
        var tipo = itemDB.get();
        item.setTasaInteres(tipo.getPorcentajeInteres());
        switch (item.getTipoFormula()) {
            case "F1":
                lista = this.metodo1(item);
                break;
            case "F2":
                lista = this.metodo2(item);
                break;
            case "F3":
                item.setTasaInteres(getTasaInteres(tipo));
                lista = this.metodo3(item);
                break;
            default:
                throw new IOException("No se encontro metodo configurado de tipo Formula");
        }
        return lista;
    }

    @Override
    public ResponseEntity<RespuestasDto> getPlanPago(String tipo, Long id) {
        Optional<List<DetallePlanPago>> optional;
        switch (tipo.toUpperCase()) {
            case "NS":
                optional = detallePlanPagoRepository.findByNumeroCreditoAndEstadoReg(id, Constants.EstadoReg.REG_ACTIVO);
                break;
            case "NP":
                optional = detallePlanPagoRepository.findByPlanPagoIdAndEstadoReg(id, Constants.EstadoReg.REG_ACTIVO);
                break;
            default:
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("Tipo de busqueda no configurado.")
                        .build());
        }
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());

        }
        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(optional.get()).build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> anularPlanDePago(Long numeroCredito, JwtUsuario user) {
        var response = getAnularPlanPago(numeroCredito, user);
        if (!response.getValidate()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }

        return ResponseEntity.ok(response);
    }

    private RespuestasDto getAnularPlanPago(Long numeroCredito, JwtUsuario user) {
        var optionalPlanPago = planPagoRepository.findByNumeroCreditoAndEstadoReg(numeroCredito,
                Constants.EstadoReg.REG_ACTIVO);
        if (optionalPlanPago.isEmpty()) {
            return RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
        }

        for (PlanPago planPagoDB : optionalPlanPago.get()) {

            var optionalDetalle = detallePlanPagoRepository.findByPlanPagoIdAndEstadoReg(planPagoDB.getPlanPagoId(),
                    Constants.EstadoReg.REG_ACTIVO);
            if (optionalDetalle.isEmpty()) {
                return RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg(Constants.Msg.NOT_FOUND)
                        .build();
            }

            optionalDetalle.get().forEach(e -> {
                e.setEstadoReg(Constants.EstadoReg.REG_INACTIVO);
                e.setUsuarioActualizacion(user.getId());
                e.setFechaActualizacion(LocalDateTime.now());
                detallePlanPagoRepository.save(e);

            });

            planPagoDB.setEstadoReg(Constants.EstadoReg.REG_INACTIVO);
            planPagoDB.setUsuarioActualizacion(user.getId());
            planPagoDB.setFechaActualizacion(LocalDateTime.now());
        }

        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO).build();
        return response;
    }

    @Override
    public ResponseEntity<RespuestasDto> getCuotaPorPagar(String tipo, Long id) {
        Optional<List<DetallePlanPago>> optional;
        switch (tipo.toUpperCase()) {
            case "NS":
                optional = detallePlanPagoRepository.findByDetallePlandePago(id);
                break;
            case "NP":
                optional = detallePlanPagoRepository.findByDetallePlandePagoId(id);
                break;
            default:
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("Tipo de busqueda no configurado.")
                        .build());
        }
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());

        }


        List<DatosPagoCuotaDto> listaCuotas = new ArrayList<>();
        optional.get().forEach(e -> {
            listaCuotas.add(DatosPagoCuotaDto.builder()
                    .planPagoId(e.getPlanPagoId())
                    .detallePlanPagoId(e.getDetallePlanPagoId())
                    .itemPlanPago(e.getItem())
                    .FechaPago(e.getFechaDePago())
                    .numeroSolicitud(e.getNumeroCredito())
                    .lineaNegocio(e.getLineaNegocio())
                    .valorCuota(e.getValorCuota())
                    .valorAbonoCuota(e.getValorAbonoCuota())
                    .valorSaldoCuota(e.getValorSaldoCuota())
                    .build());
        });
        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(listaCuotas).build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getCuotasEnMora(JwtUsuario user) {
        Optional<List<DetallePlanPago>> optional = detallePlanPagoRepository.findByCoutaApagar();

        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());

        }

        List<DatosPagoCuotaDto> listaCuotas = new ArrayList<>();
        optional.get().forEach(e -> {

            Optional<IInfoBasicoCliente> opInfoCliente = solicitudRepository.obtenerInfoClientePorNroCredito(e.getNumeroCredito());

            listaCuotas.add(DatosPagoCuotaDto.builder()
                    .planPagoId(e.getPlanPagoId())
                    .detallePlanPagoId(e.getDetallePlanPagoId())
                    .itemPlanPago(e.getItem())
                    .FechaPago(e.getFechaDePago())
                    .numeroSolicitud(e.getNumeroCredito())
                    .lineaNegocio(e.getLineaNegocio())
                    .valorCuota(e.getValorCuota())
                    .valorAbonoCuota(e.getValorAbonoCuota())
                    .valorSaldoCuota(e.getValorSaldoCuota())
                    .diasMora(e.getDiasMora())
                    .infoCliente(opInfoCliente.orElse(null))
                    .build());
        });
        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(listaCuotas).build();
        return ResponseEntity.ok(response);

    }

    @Override
    public ResponseEntity<RespuestasDto> procesoCuotasEnMora(JwtUsuario user) {
        Optional<List<DetallePlanPago>> optional = detallePlanPagoRepository.findByCoutaMora();

        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.OK).body(RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());

        }

        if (Objects.isNull(user)) {
            user = JwtUsuario.builder().id("CRON").build();
        }

        JwtUsuario finalUser = user;
        optional.get().forEach(e -> {
            e.setEstadoCuota(Constants.EstadoCuota.MORA_PAGO);
            e.setUsuarioCreacion(finalUser.getId());
            e.setFechaActualizacion(LocalDateTime.now());
            e.setDiasMora(Common.getDaysDiffDate(e.getFechaDePago(), new Date()));
            detallePlanPagoRepository.save(e);
        });

        List<InfoMoras> listMoras = detallePlanPagoRepository.findByInfoCorreoMora();
        listMoras.forEach(m->ingresarEnvioCorreoMoras(m,finalUser));

        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.PROCESS_FINISHED).build();
        return ResponseEntity.ok(response);
    }

    private void ingresarEnvioCorreoMoras(InfoMoras e,JwtUsuario user) {
        if(Objects.nonNull(e) && Objects.nonNull(e.getCorreoElectronico())){
            MensajeDto mensajeDto = MensajeDto.builder()
                    .asunto("Pago de cuota en mora")
                    .correo(e.getCorreoElectronico())
                    .html(true)
                    .text(Constants.PLANTILLA.MORA)
                    .intentos(2)
                    .adjunto(false).estado(Constants.EstadoEnvio.PENDIENTE).build();
            long valorRed = Math.round(e.getValorMora());
            mensajeInterfaz.guardarEnvioMensaje(user,mensajeDto,
                    e.getNombreCompleto(),e.getNroCredito().toString(),
                   String.valueOf(valorRed),
                    e.getDiasMora().toString());
        }
    }

    @Override
    public ResponseEntity<RespuestasDto> getCuotaPagadas(String tipo, Long id) {
        Optional<List<DetallePlanPago>> optional;
        switch (tipo.toUpperCase()) {
            case "NS":
                optional = detallePlanPagoRepository.findByCuotasPagadas(id);
                break;
            default:
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                        .validate(false)
                        .status(HttpStatus.NOT_FOUND.value())
                        .msg("Tipo de busqueda no configurado.")
                        .build());
        }
        if (optional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build());

        }

        List<DatosPagoCuotaDto> listaCuotas = new ArrayList<>();
        optional.get().forEach(e -> {
            listaCuotas.add(DatosPagoCuotaDto.builder()
                    .planPagoId(e.getPlanPagoId())
                    .detallePlanPagoId(e.getDetallePlanPagoId())
                    .itemPlanPago(e.getItem())
                    .FechaPago(e.getFechaDePago())
                    .numeroSolicitud(e.getNumeroCredito())
                    .lineaNegocio(e.getLineaNegocio())
                    .valorCuota(e.getValorCuota())
                    .valorAbonoCuota(e.getValorAbonoCuota())
                    .valorSaldoCuota(e.getValorSaldoCuota())
                    .estadoCuota(e.getEstadoCuota())
                    .build());
        });
        RespuestasDto response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(listaCuotas).build();
        return ResponseEntity.ok(response);
    }

    private List<PlanPagoDto> metodo1(DatosPlanPagoDto item) throws ParseException {
        List<PlanPagoDto> lista = new ArrayList<>();

        Double valorInteres = 0.0;
        Double saldoFinal = 0.0;
        Double valorCuota = 0.0;
        Double valorSeguro = 0.0;
        Double cuotaManejo = 0.0;
        Double seguro = 0.0;
        Double tasaInteres = item.getTasaInteres();
        Double capital = item.getMonto() / item.getPlazo();
        Double saldoInicial = item.getMonto();
        valorSeguro = seguro / item.getPlazo();

        String fechaInicial = dateUtils.simpleDateFormat(Constants.FormatDate.DATE_YYYY_MM).format(new Date());
        fechaInicial += "-" + item.getDiaDePago();

        for (int i = 1; i <= item.getPlazo(); i++) {
            valorInteres = saldoInicial * tasaInteres;
            saldoFinal = saldoInicial - capital;

            fechaInicial = dateUtils.getNextDate(fechaInicial, item.getDiaDePago());

            if (saldoFinal < 0) {
                saldoFinal = 0.0;
            }

            valorCuota = valorInteres + capital + cuotaManejo + seguro;

            var plan = PlanPagoDto.builder()
                    .item(i)
                    .numeroCredito(item.getNumeroSolicitud())
                    .idSimulacion(item.getIdSimulacion())
                    .fechaDePago(fechaInicial)
                    .saldoInicial(saldoInicial)
                    .valorInteres(valorInteres)
                    .saldoCapital(capital)
                    .cuotaManejo(cuotaManejo)
                    .valorSeguro(valorSeguro)
                    .valorCuota(valorCuota)
                    .saldoFinal(saldoFinal)
                    .build();
            lista.add(plan);
            saldoInicial = saldoFinal;
        }
        return lista;
    }

    private List<PlanPagoDto> metodo2(DatosPlanPagoDto item) throws ParseException {
        List<PlanPagoDto> lista = new ArrayList<>();

        Double valorInteres = 0.0;
        Double saldoFinal = 0.0;
        Double valorCuota = 0.0;
        Double valorSeguro = 0.0;
        Double cuotaManejo = 0.0;
        Double seguro = 0.0;
        Double tasaInteres = item.getTasaInteres();
        Double capital = item.getMonto() / item.getPlazo();
        Double saldoInicial = item.getMonto();
        valorSeguro = seguro / item.getPlazo();
        valorInteres = saldoInicial * tasaInteres;

        String fechaInicial = dateUtils.simpleDateFormat(Constants.FormatDate.DATE_YYYY_MM).format(new Date());
        fechaInicial += "-" + item.getDiaDePago();

        for (int i = 1; i <= item.getPlazo(); i++) {
            saldoFinal = saldoInicial - capital;
            if (saldoFinal < 0) {
                saldoFinal = 0.0;
            }

            fechaInicial = dateUtils.getNextDate(fechaInicial, item.getDiaDePago());

            valorCuota = valorInteres + capital + cuotaManejo + seguro;
            var plan = PlanPagoDto.builder()
                    .item(i)
                    .numeroCredito(item.getNumeroSolicitud())
                    .idSimulacion(item.getIdSimulacion())
                    .fechaDePago(fechaInicial)
                    .saldoInicial(saldoInicial)
                    .valorInteres(valorInteres)
                    .saldoCapital(capital)
                    .cuotaManejo(cuotaManejo)
                    .valorSeguro(valorSeguro)
                    .valorCuota(valorCuota)
                    .saldoFinal(saldoFinal)
                    .build();
            lista.add(plan);
            saldoInicial = saldoFinal;
        }
        return lista;
    }

    private List<PlanPagoDto> metodo3(DatosPlanPagoDto item) throws ParseException {
        List<PlanPagoDto> lista = new ArrayList<>();

        Double valorInteres = 0.0;
        Double saldoFinal = 0.0;
        Double valorCuota = 0.0;
        Double valorSeguro = 0.0;
        Double cuotaManejo = 0.0;
        Double seguro = 0.0;
        Double tasaInteres = (item.getTasaInteres() >= 1 ? (item.getTasaInteres() / 100) : item.getTasaInteres());
        Double tasaInteresMasUno = 1 + tasaInteres;
        Double valorPotencia = (Common.potencia(tasaInteresMasUno, item.getPlazo()));
        Double valorCuotaFija = (item.getMonto() * ((valorPotencia * tasaInteres) / (valorPotencia - 1)));
        Double saldoInicial = item.getMonto();

        Double capital = Double.valueOf(0);

        valorSeguro = seguro / item.getPlazo();

        String fechaInicial = dateUtils.simpleDateFormat(Constants.FormatDate.DATE_YYYY_MM).format(new Date());
        fechaInicial += "-" + item.getDiaDePago();

        for (int i = 1; i <= item.getPlazo(); i++) {
            valorInteres = Precision.round(saldoInicial * tasaInteres, 0);
            capital = Precision.round((valorCuotaFija - valorInteres), 0);
            saldoFinal = saldoInicial - capital;
            if (saldoFinal < 0) {
                saldoFinal = 0.0;
            }

            fechaInicial = dateUtils.getNextDate(fechaInicial, item.getDiaDePago());
            valorCuota = valorInteres + capital + cuotaManejo + seguro;

            var plan = PlanPagoDto.builder()
                    .item(i)
                    .numeroCredito(item.getNumeroSolicitud())
                    .idSimulacion(item.getIdSimulacion())
                    .fechaDePago(fechaInicial)
                    .saldoInicial(saldoInicial)
                    .valorInteres(valorInteres)
                    .saldoCapital(capital)
                    .cuotaManejo(cuotaManejo)
                    .valorSeguro(valorSeguro)
                    .valorCuota(valorCuota)
                    .saldoFinal(saldoFinal)
                    .build();
            lista.add(plan);
            saldoInicial = saldoFinal;
        }
        return lista;
    }

    private double getTasaInteres(TipoFormula tipoFormula) {
        String periodo = Common.getFechaMod(new Date(), FormatoFechaEmun.YYYYMM);
        var itemDB = tasaEfectivaAnualRepository.findByPeriodoAndTipoFormula(periodo, tipoFormula);

        return (itemDB.isPresent() ? itemDB.get().getTasaPorcentaje() : 0);
    }
}
