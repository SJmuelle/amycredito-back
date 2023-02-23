package com.pkg.spring.msvc.creditos.configuration;


import com.pkg.spring.msvc.creditos.util.security.InterceptorJwt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Component
public class InterceptorJwtConfiguration implements WebMvcConfigurer {

    @Value("${jwt.security.enabled}")
    private boolean securityEnabled;

    @Autowired
    private InterceptorJwt interceptorJwt;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        if(securityEnabled){
            registry.addInterceptor(interceptorJwt);
        }
    }
}
