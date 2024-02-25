package com.pkg.spring.msvc.creditos.interfaces.utility;

import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.system.MensajeDto;

public interface MensajeInterfaz {

    void guardarEnvioMensaje(JwtUsuario user,
                             MensajeDto dto,
                             String... argumentos);
    void enviarMensaje(JwtUsuario user,
                             MensajeDto dto,
                             String... argumentos);

    void procesoEnvioCorreoMaxivos(JwtUsuario user);
}
