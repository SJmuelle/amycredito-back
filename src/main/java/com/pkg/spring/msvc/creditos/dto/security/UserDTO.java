package com.pkg.spring.msvc.creditos.dto.security;

import lombok.Builder;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;

import java.io.Serializable;

@Data
@Builder
public class UserDTO implements Serializable {

    @Value("${user.username}")
    private String username;

    @Value("${user.name}")
    private  String name;

    @Value("${user.identification}")
    private  String identification;
}
