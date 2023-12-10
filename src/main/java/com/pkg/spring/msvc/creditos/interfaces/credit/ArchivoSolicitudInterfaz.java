package com.pkg.spring.msvc.creditos.interfaces.credit;

import com.pkg.spring.msvc.creditos.dto.credit.AnularDocumentoDto;
import com.pkg.spring.msvc.creditos.dto.credit.StepDatosDocumentosDto;
import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.credit.ArchivoSolicitud;
import com.pkg.spring.msvc.creditos.entity.general.ArchivoDigital;
import org.springframework.http.ResponseEntity;

public interface ArchivoSolicitudInterfaz {
    ResponseEntity<RespuestasDto> getAllNumeroCredito(Long lineaNegocio, Long numeroCredito);
    ResponseEntity<RespuestasDto> subirArchivo(StepDatosDocumentosDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> anularDocumento(AnularDocumentoDto item, JwtUsuario user);
    ResponseEntity<RespuestasDto> getBase64Documento(Long numeroCredito, Long archivoSolicitud);
    ResponseEntity<RespuestasDto> getBase64DocumentoLlenado(Long numeroCredito, Long archivoSolicitud, JwtUsuario user);
    ResponseEntity<RespuestasDto> getHistorialDocumentoBase64(Long numeroCredito,  Long archivoSolicitudId, Long archivoSolicitud);

}
