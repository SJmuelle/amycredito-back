package com.pkg.spring.msvc.creditos.dto.security;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
public class JwtUsuario {
    @JsonProperty(value = "id")
    private String id;
    @JsonProperty(value = "name")
    private String name;
    @JsonProperty(value = "email")
    private String email;
    @JsonProperty(value = "avatar")
    private String avatar;
    @JsonProperty(value = "status")
    private String status;
    @JsonProperty(value = "type")
    private String type;
    @JsonProperty(value = "userName")
    private String userName;

}
