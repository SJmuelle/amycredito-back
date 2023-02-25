package com.pkg.spring.msvc.creditos.dto.security;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class JwtResponse {

    @JsonProperty(value = "access_token")
    private String accessToken;
    @JsonProperty(value = "user")
    private JwtUsuario user;

    @JsonProperty(value = "token_type")
    private String tokenType;

    @JsonProperty(value = "expires_in")
    private int expiresIn;

    @JsonProperty(value = ".issued")
    private String issued;

    @JsonProperty(value = ".expired")
    private String expires;

}
