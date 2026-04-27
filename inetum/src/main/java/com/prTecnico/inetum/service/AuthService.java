package com.prTecnico.inetum.service;

import com.prTecnico.inetum.config.JwtTokenProvider;
import com.prTecnico.inetum.dto.JwtResponseDto;
import com.prTecnico.inetum.dto.LoginRequestDto;
import com.prTecnico.inetum.model.User;
import com.prTecnico.inetum.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class AuthService {
    private static  final Logger LOG = LoggerFactory.getLogger(UserService.class);

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;


    @Autowired
    public AuthService(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider, UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userRepository = userRepository;
    }

    public JwtResponseDto authenticateUser(LoginRequestDto loginRequest){
        LOG.info("Intento de login para usuario: {}", loginRequest.getUsername());

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = tokenProvider.generateToken(authentication);

        User user  = userRepository.findByUsername(loginRequest.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        LocalDateTime expiresAt = LocalDateTime.now()
                .plusSeconds(tokenProvider.getExpirationMs()/1000);

        LOG.info("Login existoso para usuario: {}", loginRequest.getUsername());

        return new JwtResponseDto(jwt,"Bearer",expiresAt, user.getId());
    }

}
