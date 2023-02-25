package com.pkg.spring.msvc.creditos.util.security;

import com.pkg.spring.msvc.creditos.util.general.Constants;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


@Component
public class InterceptorJwt implements HandlerInterceptor {

    @Value("${jwt.token.auth.path}")
    private  String authPath;

    @Value("${jwt.excluded.path}")
    private String excluded;

    @Autowired
    private JwtIO jwtIO;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {

        boolean validate=false;

        String uri=request.getRequestURI();

        if(uri.equals(authPath)||excluded(uri)){
            validate=true;
        }

        if (!validate
                && request.getHeader(Constants.Name.AUTHORIZATION)!=null
                && !request.getHeader(Constants.Name.AUTHORIZATION).isEmpty()
        ){

            String token =request.getHeader(Constants.Name.AUTHORIZATION).replaceAll("(?i)"+Constants.Name.BEARER,"").trim();

            validate=!jwtIO.validateToken(token, request);
        }

        if (!validate){
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
        }
        return validate;
    }

    private boolean excluded(String path) {
        boolean result = false;

            if(!excluded.equals("#") && excluded.equals(path)){
                result=true;
            }

        return result;
    }
}
