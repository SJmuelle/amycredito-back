package com.pkg.spring.msvc.creditos.services.credit;

import com.itextpdf.text.DocumentException;
import com.itextpdf.text.pdf.AcroFields;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.PdfStamper;
import com.pkg.spring.msvc.creditos.dto.credit.*;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.credit.ArchivoSolicitud;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import com.pkg.spring.msvc.creditos.interfaces.credit.ArchivoSolicitudInterfaz;
import com.pkg.spring.msvc.creditos.mapper.credit.InfoConsultaMapper;
import com.pkg.spring.msvc.creditos.repository.credit.ArchivoSolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.credit.SolicitudRepository;
import com.pkg.spring.msvc.creditos.repository.general.ArchivoDigitalRepository;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import com.pkg.spring.msvc.creditos.util.general.PdfGenerador;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class ArchivoSolicitudService implements ArchivoSolicitudInterfaz {

    private final ArchivoSolicitudRepository repository;
    private final ArchivoDigitalRepository archivoDigitalRepository;
    private final SolicitudRepository solicitudRepository;
    //private final InfoConsultaMapper infoConsultaMapper;

    public ArchivoSolicitudService(ArchivoSolicitudRepository repository,
                                   ArchivoDigitalRepository archivoDigitalRepository,
                                   SolicitudRepository solicitudRepository
            //, InfoConsultaMapper infoConsultaMapper
    ) {
        this.repository = repository;
        this.archivoDigitalRepository = archivoDigitalRepository;
        this.solicitudRepository = solicitudRepository;
        //this.infoConsultaMapper = infoConsultaMapper;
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
    public ResponseEntity<RespuestasDto> getBase64DocumentoLlenado(Long numeroCredito, Long archivoSolicitud) {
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
        InfoBasicoCliente result = InfoBasicoCliente.builder()
                .celular(opInfo.get().getCelular())
                .nombreCompleto(opInfo.get().getNombreCompleto())
                .nombre_cliente(2323L)
                .telefono(opInfo.get().getTelefono())
                .build();
        this.consutruirPdfCliente(archivoSolicitud, numeroCredito,result);
        return null;
    }

    @Override
    public ResponseEntity<RespuestasDto> getHistorialDocumentoBase64(Long numeroCredito, Long archivoSolicitudId, Long cartegoriaArchivoId) {
        RespuestasDto response;
        var optional = repository.findByIdAndNumeroCreditoAndEstadoReg(cartegoriaArchivoId, numeroCredito,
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

    public void consutruirPdfCliente(Long idArchivo, Long nroCredito, InfoBasicoCliente info) {
        Optional<ArchivoDigital> opArchivo = archivoDigitalRepository.findById(idArchivo);
        if (opArchivo.isEmpty()) {
            return;
        }
        if (!(Constants.App.SI.equals(opArchivo.get().getDescargable()))) {
            return;
        }
        if (opArchivo.get().getRutaPlantilla() == null ||
                opArchivo.get().getRutaPlantilla().trim().isEmpty()) {
            return;
        }

        String rutaBase = opArchivo.get().getRutaArchivo() + "/TEMP/" + nroCredito;
        String rutaPaths, nameFile =
                nroCredito + "_" + opArchivo.get().getNombreFile() + "_" + System.currentTimeMillis();

        rutaPaths = rutaBase + "/" + nameFile + "." + Constants.TipoArchivo.PDF;
        try {
            PdfReader reader = new PdfReader(opArchivo.get().getRutaPlantilla());
            Common.createMkdir(rutaPaths);
            PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(rutaPaths));
            generarColumnasPdf(stamper, info);
            // campos = stamper.getAcroFields().getFields();
        } catch (DocumentException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    private void generarColumnasPdf(PdfStamper stamper, InfoBasicoCliente info) throws DocumentException {
        try {
            AcroFields acroFields = stamper.getAcroFields();
            Map<String, AcroFields.Item> campos = acroFields.getFields();
            for (var entry : campos.entrySet()) {
                Class c = info.getClass();
                Field[] file = info.getClass().getFields();
                if(existCampo(c,entry.getKey())) {
                    Field nameField = c.getField(entry.getKey());
                    String nameValue = (String) nameField.get(info);
                    acroFields.setField(entry.getKey(), nameValue);
                }
            }
        } catch (Exception e) {
            throw new DocumentException(e.getMessage());
        }
    }
    private boolean existCampo(Class clase, String key){
        try {
            for(Field field : clase.getFields()){
                if (field.getName().equals(key)) return true;
            }
           // Field nameField = clase.getField(key);
            return false;
        } catch (Exception e) {
            return false;
        }
    }

}
