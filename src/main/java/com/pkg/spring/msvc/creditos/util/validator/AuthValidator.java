package com.pkg.spring.msvc.creditos.util.validator;

import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.LoginRequest;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.repository.security.UsuarioRepository;
import com.pkg.spring.msvc.creditos.util.exceptions.ApiAuthorized;
import com.pkg.spring.msvc.creditos.util.general.Common;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.util.Optional;

@Service
public class AuthValidator {

    private final UsuarioRepository repository;

    public AuthValidator(UsuarioRepository repository) {
        this.repository = repository;
    }

    public RespuestasDto validateLogin(LoginRequest login, BindingResult result) throws ApiAuthorized {
        if(result.hasErrors()) {
            return Common.jsonToValidate(result);
        }

        Optional<Usuario>  userDB = repository.findByUserNameAndPassword(login.getUsername(), login.getPassword());
        if (!userDB.isPresent()){
            message("Invalid username or password");
        }
        return RespuestasDto.builder()
                                .validate(userDB.isPresent())
                                .status(HttpStatus.OK.value())
                                .msg(Constants.Msg.GET_INFO)
                                .data(userDB.get()).build();
    }

    private void message (String message) throws ApiAuthorized {
        throw new ApiAuthorized(message);
    }
}
