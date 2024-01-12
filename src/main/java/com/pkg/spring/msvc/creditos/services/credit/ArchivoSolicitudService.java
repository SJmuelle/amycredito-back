package com.pkg.spring.msvc.creditos.services.credit;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.credit.ArchivoSolicitud;
import com.pkg.spring.msvc.creditos.entity.credit.Pagare;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.interfaces.credit.ArchivoSolicitudInterfaz;
import com.pkg.spring.msvc.creditos.mapper.credit.DatoReporteMapper;
import com.pkg.spring.msvc.creditos.repository.credit.ArchivoSolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.credit.PagareRepository;
import com.pkg.spring.msvc.creditos.repository.credit.SolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.general.ArchivoDigitalRepository;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import com.pkg.spring.msvc.creditos.util.general.PdfGenerador;
import lombok.extern.java.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.*;

@Log
@Service
public class ArchivoSolicitudService implements ArchivoSolicitudInterfaz {

    private final ArchivoSolicitudRepository repository;
    private final ArchivoDigitalRepository archivoDigitalRepository;
    private final SolicitudRepository solicitudRepository;
    private final DatoReporteMapper infoConsultaMapper;
    private final PagareRepository pagareRepository;
    private final org.apache.commons.logging.Log LOGGER = LogFactory.getLog(this.getClass());


    public ArchivoSolicitudService(ArchivoSolicitudRepository repository,
                                   ArchivoDigitalRepository archivoDigitalRepository,
                                   SolicitudRepository solicitudRepository,
                                   DatoReporteMapper infoConsultaMapper, PagareRepository pagareRepository) {
        this.repository = repository;
        this.archivoDigitalRepository = archivoDigitalRepository;
        this.solicitudRepository = solicitudRepository;
        this.infoConsultaMapper = infoConsultaMapper;
        this.pagareRepository = pagareRepository;
    }

    @Override
    public ResponseEntity<RespuestasDto> getAllNumeroCredito(Long lineaCredito, Long numeroCredito) {
        RespuestasDto response;

        List<ArchivoDigital> optional = archivoDigitalRepository.findByLineaNegocio(lineaCredito);
        if (optional.size() == 0) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }
        List<InfoDocumentosSolicitudDto> listaDocumento = new ArrayList<>();
        optional.stream().forEach((val) -> {
            var item = InfoDocumentosSolicitudDto.builder()
                    .numeroSolicitud(numeroCredito)
                    .tipoTercero(val.getTipoTercero())
                    .nombreArchivo(val.getDescripcion())
                    .archivoDigital(val.getId())
                    .cartegoriaDigital(val.getCategoriaArchivo())
                    .lineaNegocio(val.getLineaNegocio())
                    .requeridoCliente(val.getRequeridoCliente())
                    .archivoDescargable(val.getDescargable())
                    .requeridoFabrica(val.getRequeridoFabrica())
                    .build();
            var sol = repository.findByNumeroCreditoAndArchivoDigitalAndEstadoReg(numeroCredito,
                    val.getId(),
                    Constants.EstadoReg.REG_ACTIVO);
            if (sol.isPresent()) {
                item.setArchivoCargado("S");
                item.setArchivoSolicitud(sol.get().getId());
                item.setExtensionArchivo(sol.get().getExtensionArchivo());
            } else {
                item.setArchivoCargado("N");
                item.setExtensionArchivo("");
            }
            listaDocumento.add(item);
        });

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(listaDocumento)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> subirArchivo(StepDatosDocumentosDto item, JwtUsuario user) {
        RespuestasDto response;
        if (!solicitudRepository.existsById(item.getNumeroSolicitud())) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND_FORMAT)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }

        var optArchivo = archivoDigitalRepository.findById(item.getArchivoDigital());

        if (optArchivo.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND_FORMAT)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }

        if (!Common.validateExtToFile(item.getExtensionArchivo())) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("Extension de archivo no valida.")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);
        }

        var archivoDB = optArchivo.get();

        var optArchivoSol = repository.findByNumeroCreditoAndArchivoDigitalAndEstadoReg(
                item.getNumeroSolicitud(),
                archivoDB.getId(),
                Constants.EstadoReg.REG_ACTIVO);
        if (optArchivoSol.isPresent()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.CONFLICT.value())
                    .msg(Constants.Msg.CONFLICT)
                    .build();
            return ResponseEntity.status(HttpStatus.CONFLICT.value()).body(response);
        }

        String rutaBase = archivoDB.getRutaArchivo() + "/" + item.getNumeroSolicitud();

        if (!Common.createMkdir(rutaBase)) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se pudo crear la ruta ")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);
        }
        String rutaPaths, nameFile = item.getNumeroSolicitud() + "_" + archivoDB.getNombreFile() + "_" + System.currentTimeMillis();

        rutaPaths = rutaBase + "/" + nameFile + "." + item.getExtensionArchivo();
        if (!Common.convertBase64ToFile(rutaPaths, item.getBase64())) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se pudo crear la ruta ")
                    .build();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body(response);
        }

        var archivoSol = ArchivoSolicitud.builder()
                .lineaNegocio(item.getLineaNegocio())
                .numeroCredito(item.getNumeroSolicitud())
                .tipoTercero(item.getTipoTercero())
                .archivoDigital(archivoDB.getId())
                .extensionArchivo(item.getExtensionArchivo())
                .rutaBase(rutaBase)
                .rutaArchivo(rutaPaths)
                .nombreDocumento(nameFile)
                .fechaCreacion(LocalDateTime.now())
                .estadoReg(Constants.EstadoReg.REG_ACTIVO)
                .usuarioCreacion(user.getId()).build();

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.SAVE)
                .data(repository.save(archivoSol))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> anularDocumento(AnularDocumentoDto item, JwtUsuario user) {
        RespuestasDto response;

        var optional = repository.findByIdAndNumeroCreditoAndArchivoDigitalAndEstadoReg(
                item.getArchivoSolicitud(),
                item.getNumeroSolicitud(),
                item.getArchivoDigital(),
                Constants.EstadoReg.REG_ACTIVO);
        if (optional.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }
        ArchivoSolicitud archivoSolicitudDB = optional.get();
        archivoSolicitudDB.setEstadoReg(Constants.EstadoReg.REG_INACTIVO);
        archivoSolicitudDB.setFechaActualizacion(LocalDateTime.now());
        archivoSolicitudDB.setUsuarioActualizacion(user.getId());

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.UPDATE)
                .data(repository.save(archivoSolicitudDB))
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getBase64Documento(Long numeroCredito, Long archivoSolicitud) {
        RespuestasDto response;
        var optional = repository.findByNumeroCreditoAndIdAndEstadoReg(numeroCredito,
                archivoSolicitud,
                Constants.EstadoReg.REG_ACTIVO);
        if (optional.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }

        ArchivoSolicitud fileDB = optional.get();

        var info = InfoDocumentoBase64Dto.builder()
                .numeroSolicitud(numeroCredito)
                .archivoSolicitud(archivoSolicitud)
                .nombreArchivo(fileDB.getNombreDocumento())
                .extensionArchivo(fileDB.getExtensionArchivo())
                .base64(Common.convertFileToBase64(fileDB.getRutaArchivo()))
                .build();

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(info)
                .build();
        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<RespuestasDto> getBase64DocumentoLlenado(Long numeroCredito,
                                                                   Long archivoSolicitud,
                                                                   JwtUsuario user) {
        PdfGenerador pdf = new PdfGenerador();
        Optional<IInfoBasicoCliente> opInfo = solicitudRepository.obtenerInfoClientePorNroCredito(numeroCredito);
        if (opInfo.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value())
                    .body(RespuestasDto.builder()
                            .validate(false)
                            .status(HttpStatus.NOT_FOUND.value())
                            .msg(Constants.Msg.NOT_FOUND_FORMAT.formatted("del numero de solicitud."))
                            .build());
        }

        InfoBasicoCliente infoPdf = procesoDataExcel(opInfo.get(), user);

        RespuestasDto resp = this.consutruirPdfCliente(archivoSolicitud, numeroCredito, infoPdf);
        if (!resp.getValidate()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST.value())
                    .body(resp);
        }
        String base64 = getBase64(resp);
        return ResponseEntity.ok(RespuestasDto.builder()
                .validate(true)
                .msg(Constants.Msg.PROCESS_FINISHED)
                .data(base64)
                .build());
    }

    private static String getBase64(RespuestasDto resp) {
        String base64 = Common.convertFileToBase64(resp.getData().toString());
        Common.deleteFile(resp.getData().toString());
        return base64;
    }

    @Override
    public ResponseEntity<RespuestasDto> getHistorialDocumentoBase64(Long numeroCredito,
                                                                     Long archivoSolicitudId,
                                                                     Long cartegoriaArchivoId) {
        RespuestasDto response;
        var optional = repository.findByArchivoDigitalAndNumeroCreditoAndEstadoReg(cartegoriaArchivoId, numeroCredito,
                Constants.EstadoReg.REG_INACTIVO);
        if (optional.isEmpty()) {
            response = RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.NOT_FOUND.value())
                    .msg(Constants.Msg.NOT_FOUND)
                    .build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND.value()).body(response);
        }
        List<InfoDocumentoBase64Dto> listaHistorico = new ArrayList();
        optional.ifPresent(referencias -> referencias.forEach((e) -> {
            listaHistorico.add(InfoDocumentoBase64Dto.builder()
                    .numeroSolicitud(numeroCredito)
                    .fechaArchivo(e.getFechaCreacion())
                    .archivoSolicitud(archivoSolicitudId)
                    .nombreArchivo(e.getNombreDocumento())
                    .extensionArchivo(e.getExtensionArchivo())
                    .base64(Common.convertFileToBase64(e.getRutaArchivo()))
                    .build());

        }));

        response = RespuestasDto.builder()
                .validate(true)
                .status(HttpStatus.OK.value())
                .msg(Constants.Msg.GET_INFO)
                .data(listaHistorico)
                .build();
        return ResponseEntity.ok(response);
    }

    private InfoBasicoCliente procesoDataExcel(IInfoBasicoCliente info, JwtUsuario user){

        InfoBasicoCliente data = infoConsultaMapper.mapToDto(info);
        if(Objects.isNull(info.getNumeroPagare())){
            Pagare pagare = new Pagare();
            pagare.setLineaNegocio(info.getLineaNegocio());
            pagare.setFechaPagare(new Date());
            pagare.setUsuarioCreacion(user.getId());
            pagare.setNumeroCredito(info.getNumeroCredito());
            var pagareDB = pagareRepository.save(pagare);
            var opsolicitud = solicitudRepository.findById(info.getNumeroCredito());
            opsolicitud.get().setNroPagare(pagareDB.getPagareId());
            solicitudRepository.save(opsolicitud.get());
            data.setNumeroPagare(pagareDB.getPagareId());
        }

        return data;
    }

    public RespuestasDto consutruirPdfCliente(Long idArchivo, Long nroCredito, InfoBasicoCliente info) {
        Optional<ArchivoDigital> opArchivo = archivoDigitalRepository.findById(idArchivo);
        if (opArchivo.isEmpty()) {
            return RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("No se encontro informacion del archivo.").build();
        }
        if (!(Constants.App.SI.equals(opArchivo.get().getDescargable()))) {
            return RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("El archivo no tiene configurado para descargable.").build();
        }
        if (opArchivo.get().getRutaPlantilla() == null ||
                opArchivo.get().getRutaPlantilla().trim().isEmpty()) {
            return RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("El archivo no tiene configurado la ruta de la plantilla.").build();
        }

        String rutaBase = opArchivo.get().getRutaArchivo() + "/TEMP/" + nroCredito;
        String rutaPaths, nameFile =
                nroCredito + "_" + opArchivo.get().getNombreFile() + "_" + System.currentTimeMillis();

        rutaPaths = rutaBase + "/" + nameFile + "." + Constants.TipoArchivo.PDF;
        PdfReader reader;
        PdfStamper stamper;
        try {
            reader = new PdfReader(opArchivo.get().getRutaPlantilla());
            Common.createMkdir(rutaPaths);
            stamper = new PdfStamper(reader, new FileOutputStream(rutaPaths));
            generarColumnasPdf(stamper, info);
            stamper.close();
            reader.close();
            return RespuestasDto.builder()
                    .validate(true)
                    .status(HttpStatus.OK.value())
                    .data(rutaPaths).build();
        } catch (DocumentException | IOException e) {
            return RespuestasDto.builder()
                    .validate(false)
                    .status(HttpStatus.BAD_REQUEST.value())
                    .msg("Se presento error inesperado al crear el archivo pdf").build();
        }
    }

    private void generarColumnasPdf(PdfStamper stamper, InfoBasicoCliente info) throws DocumentException {
        try {
            AcroFields acroFields = stamper.getAcroFields();
            Map<String, AcroFields.Item> campos = acroFields.getFields();
            Map<String, Object> camposValues = info.camposMaps();

            for (var entry : campos.entrySet()) {
                if (existCampo(camposValues, entry.getKey())) {
                    String valueCampo = getCampoValue(camposValues, entry.getKey());
                    acroFields.setField(entry.getKey(), valueCampo);
                }
            }
        } catch (Exception e) {
            throw new DocumentException(e.getMessage());
        }
    }

    private String getCampoValue(Map<String, Object> campos, String key) {
       return campos.containsKey(key)?campos.get(key).toString():"";
    }

    private boolean existCampo(Map<String, Object> campos, String key) {
        try {
            return campos.containsKey(key);
        } catch (Exception e) {
            return false;
        }
    }

}
