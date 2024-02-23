package com.pkg.spring.msvc.creditos.services.utility;

import com.pkg.spring.msvc.creditos.dto.system.HelperMail;
import com.pkg.spring.msvc.creditos.interfaces.utility.IEmailService;
import com.pkg.spring.msvc.creditos.util.general.EmailGenerador;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmailService implements IEmailService {

    @Autowired
    private EmailGenerador emailGenerador;

    @Override
    public void envioCorreo(HelperMail details) {
        try {
            emailGenerador.sendMail(details);
            guardarLog(details, "ENVIADO");
        } catch (MessagingException e) {
            guardarLog(details, "ERROR");
        }
    }

    private void guardarLog(HelperMail details, String estado) {
        //TODO: INGRESAR LOG
    }

}
