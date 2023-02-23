package com.pkg.spring.msvc.creditos.dto.security;

import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;


@Getter @Setter
public class LoginRequest {
    @NotBlank(message = Constants.Msg.TK_NOT_BLANK)
    @NotNull(message = Constants.Msg.TK_NOT_NULL)
    private String username;
    @NotBlank(message = Constants.Msg.TK_NOT_BLANK)
    @NotNull(message = Constants.Msg.TK_NOT_NULL)
    private String password;
}