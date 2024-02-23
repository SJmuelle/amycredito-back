package com.pkg.spring.msvc.creditos.util.general;

import com.pkg.spring.msvc.creditos.dto.system.HelperMail;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMailMessage;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.Objects;

@Component
public class EmailGenerador {

    @Autowired
    private JavaMailSender javaMailSender;

    @Value("${spring.mail.username}")
    private String sender;

    public void sendMail(HelperMail helperMail) throws MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        mimeMessage.setSubject(helperMail.getSubject());
        getMimeMessageHelper(mimeMessage, helperMail);
        javaMailSender.send(mimeMessage);
    }

    public void getMimeMessageHelper(MimeMessage mimeMessage, HelperMail helperMail)
            throws MessagingException {

        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);
        helper.setTo(helperMail.getTo());
        helper.setFrom(sender);

        if (Objects.nonNull(helperMail.getHtml()) && helperMail.getHtml()) {
            helper.setText(helperMail.getText(), true);
        } else {
            helper.setText(helperMail.getText());
        }
        if (Objects.nonNull(helperMail.getAdjunto()) && helperMail.getAdjunto()) {
            // Adding the attachment
            FileSystemResource file
                    = new FileSystemResource(
                    new File(helperMail.getAttachment()));
            helper.addAttachment(Objects.requireNonNull(file.getFilename()), file);
        }
    }
}
