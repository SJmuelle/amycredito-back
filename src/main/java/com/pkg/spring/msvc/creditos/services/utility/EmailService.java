package com.pkg.spring.msvc.creditos.services.utility;

import com.pkg.spring.msvc.creditos.dto.system.HelperMail;
import com.pkg.spring.msvc.creditos.interfaces.utility.IEmailService;
import com.pkg.spring.msvc.creditos.util.general.EmailGenerador;
import com.sun.mail.smtp.SMTPAddressFailedException;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSendException;
import org.springframework.stereotype.Service;

@Service
public class EmailService implements IEmailService {

    @Autowired
    private EmailGenerador emailGenerador;

    @Override
    public Boolean envioCorreo(HelperMail details) {
        try {
            emailGenerador.sendMail(details);
            return true;
        } catch (MessagingException | MailSendException  e) {
            return false;
        }
    }


}
