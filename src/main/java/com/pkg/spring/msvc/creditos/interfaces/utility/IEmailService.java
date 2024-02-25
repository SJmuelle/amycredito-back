package com.pkg.spring.msvc.creditos.interfaces.utility;

import com.pkg.spring.msvc.creditos.dto.system.HelperMail;

public interface IEmailService {
    // Method
    // To send a simple email
    Boolean envioCorreo(HelperMail details);
}
