package com.pkg.spring.msvc.creditos.controller.security;


import com.pkg.spring.msvc.creditos.dto.general.RespuestasDto;
import com.pkg.spring.msvc.creditos.dto.security.JwtResponse;
import com.pkg.spring.msvc.creditos.dto.security.LoginRequest;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.services.security.AuthService;
import com.pkg.spring.msvc.creditos.util.exceptions.ApiAuthorized;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import com.pkg.spring.msvc.creditos.util.validator.AuthValidator;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {
    private final AuthService authService;
    private final AuthValidator authValidator;

    public AuthController(AuthService authService, AuthValidator authValidator) {
        this.authService = authService;
        this.authValidator = authValidator;
    }

    @PostMapping( path = Constants.App.VERSION + "/token",consumes = MediaType.APPLICATION_JSON_VALUE,
                                 produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity <RespuestasDto> login(@Valid @RequestBody LoginRequest login, BindingResult result) throws ApiAuthorized {
        RespuestasDto valid = authValidator.validateLogin(login,result);
        if (!valid.getValidate()) {
            return ResponseEntity.status(valid.getStatus()).body(valid);
        }

        JwtResponse cd = authService.login((Usuario) valid.getData());
        return ResponseEntity.ok(RespuestasDto.builder()
                            .validate(true)
                            .data(cd)
                            .msg("OK")
                            .status(HttpStatus.OK.value()).build());
    }
}
