package org.codeArmy.controller;

import org.codeArmy.dto.LoginRequestDto;
import org.codeArmy.dto.LoginResponseDto;
import org.codeArmy.dto.UserRegisterRequestDto;
import org.codeArmy.dto.UserRegisterResponseDto;
import org.codeArmy.service.AuthService;
import org.codeArmy.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final AuthService authService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService, AuthService authService) {

        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserRegisterRequestDto dto) {

        return ResponseEntity.ok(authService.register(dto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto dto) {

        Authentication authentication = authenticationManager.authenticate(UsernamePasswordAuthenticationToken.unauthenticated(dto.getUsername(), dto.getPassword()));

        String token = jwtService.generateToken(authentication);

        return ResponseEntity.ok(new LoginResponseDto(token));
    }
}
