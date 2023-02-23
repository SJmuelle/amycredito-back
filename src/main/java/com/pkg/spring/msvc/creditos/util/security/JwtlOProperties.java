package com.pkg.spring.msvc.creditos.util.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "jwt")
public class JwtlOProperties {
    private Security security;
    private String timeZone;
    private String issuer;
    private Token token;
    private Exclude excluded;

    @Data
    public static class Security{
        private boolean enabled;
    }

    @Data
    public static class Token{
        private Auth auth;
        private String secret;
        private int expireIn;
    }

    @Data
    public static class Auth{
        private String path;
    }

    @Data
    public static class Exclude{
        private String path;
    }
}
