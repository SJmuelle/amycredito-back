package com.pkg.spring.msvc.creditos.services.utility;

import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.dto.system.HelperMail;
import com.pkg.spring.msvc.creditos.dto.system.MensajeDto;
import com.pkg.spring.msvc.creditos.entity.utility.Mensaje;
import com.pkg.spring.msvc.creditos.interfaces.general.GenericaInterfaz;
import com.pkg.spring.msvc.creditos.interfaces.utility.IEmailService;
import com.pkg.spring.msvc.creditos.interfaces.utility.MensajeInterfaz;
import com.pkg.spring.msvc.creditos.repository.utility.MensajeRepository;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MensajeService implements MensajeInterfaz {
    private final MensajeRepository mensajeRepository;
    private final IEmailService emailService;
    private final GenericaInterfaz genericaInterfaz;
    @Override
    @Transactional
    public void guardarEnvioMensaje(JwtUsuario user,
                                    MensajeDto dto,
                                    String... argumentos) {
        getMensajeEntity(user, dto, argumentos);
    }

    @Override
    public void enviarMensaje(JwtUsuario user, MensajeDto dto, String... argumentos) {
        Mensaje mensaje = getMensajeEntity(user, dto, argumentos);
        HelperMail helperMail = getHelperMail(mensaje);
        Boolean enviado = emailService.envioCorreo(helperMail);
        getMensajeUpdate(mensaje, enviado,user);
        mensajeRepository.save(mensaje);
    }


    @Override
    public void procesoEnvioCorreoMaxivos(JwtUsuario user) {
        Optional<List<Mensaje>> proceso = mensajeRepository.findByMensaje();
        if(proceso.isPresent()){
            for(Mensaje mensaje : proceso.get()) {
                HelperMail helperMail = getHelperMail(mensaje);
                Boolean enviado = emailService.envioCorreo(helperMail);
                getMensajeUpdate(mensaje, enviado,user);
                mensajeRepository.save(mensaje);
            }
        }
    }

    private Mensaje getMensajeEntity(JwtUsuario user, MensajeDto dto, String[] argumentos) {
        Mensaje mensaje = new Mensaje();
        mensaje.setEmail(dto.getCorreo());
        mensaje.setAsuntoCorreo(dto.getAsunto());
        mensaje.setNumeroIntento(dto.getIntentos());
        mensaje.setAplicaHtml(dto.getHtml());
        mensaje.setNombrePlantilla(dto.getText());
        mensaje.setAplicaParametro(false);
        if(Objects.nonNull(argumentos)) {
            mensaje.setAplicaParametro(true);
            mensaje.setParametros(getParametros(argumentos));
        }
        mensaje.setEstado(dto.getEstado());
        mensaje.setAplicaAdjunto(dto.getAdjunto());
        mensaje.setArchivos(mensaje.getArchivos());
        mensaje.setUsuarioCreacion(user.getId());
        mensaje.setFechaCreacion(LocalDateTime.now());
        mensaje =  mensajeRepository.save(mensaje);
        return mensaje;
    }

    private String getParametros(String[] argumentos) {
        StringBuilder cadena= new StringBuilder();
        for (int i = 0; i < argumentos.length; i++) {
            cadena.append(argumentos[i]);
            if(i< (argumentos.length -1)){
                cadena.append(",");
            }
        }
        return cadena.toString();
    }

    private void getMensajeUpdate(Mensaje mensaje, Boolean enviado, JwtUsuario user) {
        int intentoPendiente = mensaje.getNumeroIntento() - 1;
        if(enviado){
            mensaje.setEstado(Constants.EstadoEnvio.ENVIADO);
        } else if (intentoPendiente <= 0) {
            mensaje.setEstado(Constants.EstadoEnvio.PAUSADO);
        }
        mensaje.setNumeroIntento(intentoPendiente);

        mensaje.setUsuarioActualizacion(user.getId());
        mensaje.setFechaActualizacion(LocalDateTime.now());
    }

    private HelperMail getHelperMail(Mensaje mensaje) {
        HelperMail helperMail = new HelperMail();
        helperMail.setSubject(mensaje.getAsuntoCorreo());
        helperMail.setTo(mensaje.getEmail());
        helperMail.setHtml(mensaje.getAplicaHtml());
        if(mensaje.getAplicaHtml()){
            String pantillaGenerada = getPlantillaGenerada(mensaje);
            helperMail.setText(pantillaGenerada);
        }else{
            helperMail.setText(mensaje.getNombrePlantilla());
        }
        helperMail.setAdjunto(mensaje.getAplicaAdjunto());
        if(mensaje.getAplicaAdjunto()) {
            helperMail.setAttachment(mensaje.getArchivos());
        }
        return helperMail;
    }

    private String getPlantillaGenerada(Mensaje mensaje) {
        String pantillaGenerada = genericaInterfaz.getValorConstante(Constants.App.PLANTILLA, mensaje.getNombrePlantilla());
        String[] listaParam = mensaje.getParametros().split(",");

        for (int index = 0; index < listaParam.length; index++) {
            pantillaGenerada = SetParametroInPlantilla(pantillaGenerada,index,listaParam[index]);
        }
        return pantillaGenerada;
    }

    private String SetParametroInPlantilla(String plantilla, int index, String parametro){
        return plantilla.replace("{"+index+"}",parametro);
    }
}
