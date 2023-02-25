package com.pkg.spring.msvc.creditos.services.security;

import com.pkg.spring.msvc.creditos.dto.security.JwtResponse;
import com.pkg.spring.msvc.creditos.entity.security.Usuario;
import com.pkg.spring.msvc.creditos.repository.security.UsuarioRepository;
import com.pkg.spring.msvc.creditos.util.security.JwtIO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class AuthService {

    private final JwtIO jwtIO;
    private final UsuarioRepository repository;

    public AuthService(JwtIO jwtIO, UsuarioRepository repository) {
        this.jwtIO = jwtIO;
        this.repository = repository;
    }

    public JwtResponse login(Usuario user) {
        JwtResponse response =jwtIO.getGenerateToken(user);
        user.setAccessToken(response.getAccessToken());
        repository.save(user);
        return response;
    }
}
