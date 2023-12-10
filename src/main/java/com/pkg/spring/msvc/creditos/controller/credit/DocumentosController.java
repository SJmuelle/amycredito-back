package com.pkg.spring.msvc.creditos.controller.credit;

import com.pkg.spring.msvc.creditos.dto.credit.AnularDocumentoDto;
import com.pkg.spring.msvc.creditos.dto.credit.StepDatosDocumentosDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.services.credit.ArchivoSolicitudService;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping(path = "/documents")
public class DocumentosController {

    private final ArchivoSolicitudService service;

    public DocumentosController(ArchivoSolicitudService service) {
        this.service = service;
    }

    @GetMapping(Constants.App.VERSION + "/all-credito/{linea}/{nroCredito}")
    private ResponseEntity<RespuestasDto> getAllDocumentoCredito(@PathVariable("linea") Long lineaNegocio, @PathVariable("nroCredito") Long numeroCredito) {
        return service.getAllNumeroCredito(lineaNegocio, numeroCredito);
    }

    @PostMapping(Constants.App.VERSION + "/subir-archivo")
    private ResponseEntity<RespuestasDto> saveDocumento(@Valid @RequestBody StepDatosDocumentosDto doc,
                                                        @RequestAttribute("usuario") JwtUsuario user,
                                                        BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.subirArchivo(doc, user);
    }

    @PostMapping(Constants.App.VERSION + "/anular-archivo")
    private ResponseEntity<RespuestasDto> anularDocumento(@Valid @RequestBody AnularDocumentoDto doc,
                                                          @RequestAttribute("usuario") JwtUsuario user,
                                                          BindingResult result) {
        if (result.hasErrors()) {
            var validate = Common.jsonToValidate(result);
            if (!validate.getValidate()) {
                return ResponseEntity.badRequest().body(validate);
            }
        }
        return service.anularDocumento(doc, user);
    }

    @GetMapping(Constants.App.VERSION + "/descargar-archivo/{nroCredito}/{id}")
    private ResponseEntity<RespuestasDto> getBase64DocumentoCredito(@PathVariable("nroCredito") Long numeroCredito,
                                                                    @PathVariable("id") Long id) {
        return service.getBase64Documento(numeroCredito, id);
    }


    @GetMapping(Constants.App.VERSION + "/descargar-archivo-llenado/{nroCredito}/{id}")
    private ResponseEntity<RespuestasDto> getBase64DocumentoCreditoLLenado(@PathVariable("nroCredito") Long numeroCredito,
                                                                           @PathVariable("id") Long id,
                                                                           @RequestAttribute("usuario") JwtUsuario user) {
        return service.getBase64DocumentoLlenado(numeroCredito, id, user);
    }


    @GetMapping(Constants.App.VERSION + "/historial-archivo/{nroCredito}/{id}/{idCategoria}")
    private ResponseEntity<RespuestasDto> getArchivoInactivos(@PathVariable("nroCredito") Long numeroCredito,
                                                              @PathVariable("id") Long archivoSolicitudId,
                                                              @PathVariable("idCategoria") Long idCategoria
    ) {
        return service.getHistorialDocumentoBase64(numeroCredito, archivoSolicitudId, idCategoria);
    }


}
