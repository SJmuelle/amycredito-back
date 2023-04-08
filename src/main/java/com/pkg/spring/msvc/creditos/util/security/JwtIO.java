package com.pkg.spring.msvc.creditos.util.security;

import com.pkg.spring.msvc.creditos.dto.security.JwtResponse;
import com.pkg.spring.msvc.creditos.dto.security.JwtUsuario;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.util.general.Constants;
import com.pkg.spring.msvc.creditos.util.general.DateUtils;
import com.pkg.spring.msvc.creditos.util.general.GsonUtils;
import io.fusionauth.jwt.Signer;
import io.fusionauth.jwt.Verifier;
import io.fusionauth.jwt.domain.JWT;
import io.fusionauth.jwt.hmac.HMACSigner;
import io.fusionauth.jwt.hmac.HMACVerifier;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.TimeZone;


@Component
public class JwtIO {

    @Autowired
    private DateUtils dateUtils;

    @Value("${jwt.token.secret}")
    private String secret;
    @Value("${jwt.time-zone}")
    private String timeZone;
    @Value("${jwt.token.expire-in}")
    private int expiresIn;
    @Value("${jwt.issuer}")
    private String issuer;

    public JwtResponse getGenerateToken(Usuario src) {
        var user = JwtUsuario.builder()
                            .id(src.getIdentificacion())
                            .userName(src.getUserName())
                            .email(src.getEmail())
                            .name(src.getNombre())
                            .type(src.getTipoUsuario())
                            .avatar(src.getAvatarUsuario())
                            .status("A")
                            .build();
        String subject = GsonUtils.serializae(user);

        Signer signer= HMACSigner.newSHA256Signer(secret);

        TimeZone tz = TimeZone.getTimeZone(timeZone);

        ZonedDateTime now = ZonedDateTime.now(tz.toZoneId());
        ZonedDateTime zdt =now.plusMinutes(expiresIn);

        JWT jwt =new JWT()
                .setIssuer(issuer)
                .setIssuedAt(ZonedDateTime.now(tz.toZoneId()))
                .setSubject(subject)
                .setExpiration(zdt);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        return JwtResponse
                .builder()
                .user(user)
                .accessToken(JWT.getEncoder().encode(jwt,signer))
                .tokenType(Constants.Name.BEARER.trim())
                .expiresIn(expiresIn)
                .issued(now.format(formatter))
                .expires(zdt.format(formatter))
                .build();
    }

    public boolean validateToken(String encodedJWT, HttpServletRequest request){

        boolean result = false;
        try{
            JWT jwt =jwt(encodedJWT);
            result= jwt.isExpired();
            if(!result){
                var user = GsonUtils.toObject(jwt.subject,JwtUsuario.class);
                request.setAttribute("usuario",user);
            }
        }catch(Exception e){
            result=true;
        }

    return result;
    }

    public String getPayload(String encodedJWT){

        JWT jwt =jwt(encodedJWT);
        return jwt.subject;

    }

    private JWT jwt(String encodedJWT){
        Verifier verifier = HMACVerifier.newVerifier(secret);
        return JWT.getDecoder().decode(encodedJWT,verifier);
    }
}
