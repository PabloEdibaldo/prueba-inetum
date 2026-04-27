package com.prTecnico.inetum.controller;


import com.prTecnico.inetum.dto.JwtResponseDto;
import com.prTecnico.inetum.dto.LoginRequestDto;
import com.prTecnico.inetum.dto.UserRequestDto;
import com.prTecnico.inetum.dto.UserResponseDto;
import com.prTecnico.inetum.service.AuthService;
import com.prTecnico.inetum.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    @Autowired
    public AuthController(UserService userService, AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponseDto register(@RequestBody UserRequestDto request) {
        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public JwtResponseDto login(@RequestBody LoginRequestDto loginRequest) {
        return authService.authenticateUser(loginRequest);
    }
}
