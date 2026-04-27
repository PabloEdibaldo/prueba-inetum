package com.prTecnico.inetum.service;


import com.prTecnico.inetum.dto.UserRequestDto;
import com.prTecnico.inetum.dto.UserResponseDto;
import com.prTecnico.inetum.model.User;
import com.prTecnico.inetum.repository.UserRepository;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service


public class UserService {

    private static  final Logger LOG = LoggerFactory.getLogger(UserService.class);

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public UserResponseDto registerUser(UserRequestDto requestDto){
        LOG.info("Registrando usuario: {}", requestDto.getUsername());

        if(userRepository.existsByUsername(requestDto.getUsername())) throw new RuntimeException("Username already exists");

        if (userRepository.existsByEmail(requestDto.getEmail())) throw new RuntimeException("Email already exists");

        User user = new User();
        user.setUsername(requestDto.getUsername());
        user.setEmail(requestDto.getEmail());
        user.setPassword(passwordEncoder.encode(requestDto.getPassword()));
        user.setRole(requestDto.getRole() != null ?requestDto.getRole():"USER");
        user.setCreatedAt(LocalDateTime.now());

        User saved = userRepository.save(user);

        UserResponseDto response = new UserResponseDto();
        response.setUserId(saved.getId());
        response.setUsername(saved.getUsername());
        response.setEmail(saved.getEmail());
        response.setRole(saved.getRole());
        response.setCreatedAt(saved.getCreatedAt());

        return response;

    }


    public UserResponseDto getUserById(Long userId){
        LOG.info("Buscando usuario con Id: {}",userId);
        User user = userRepository.findById(userId).orElseThrow( () -> new RuntimeException("User not found:" + userId));

        LOG.info("Usuario encontrado: {}", user.getUsername());

        UserResponseDto response = new UserResponseDto();
        response.setUserId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setRole(user.getRole());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }


}
