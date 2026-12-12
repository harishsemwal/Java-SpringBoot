package org.codeArmy.controller;

import org.codeArmy.dto.UserRegisterRequestDto;
import org.codeArmy.dto.UserRegisterResponseDto;
import org.codeArmy.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/test")
public class UserController {

    private AuthService authService;

    public UserController(AuthService authService) {
        this.authService = authService;
    }

    @GetMapping("/hello")
    ResponseEntity<String> sayHello() {
        return ResponseEntity.ok("Success");
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(@RequestBody UserRegisterRequestDto userRegisterRequestDto) {
        UserRegisterResponseDto userRegisterResponseDto = authService.register(userRegisterRequestDto);
        return ResponseEntity.ok(userRegisterResponseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> login(@RequestBody UserRegisterRequestDto userRegisterRequestDto) {
        Boolean userRegisterResponseDto = authService.login(userRegisterRequestDto);
        return ResponseEntity.ok(userRegisterResponseDto);
    }

    @GetMapping("/token")
    public CsrfToken getToken(CsrfToken csrfToken) {
        return csrfToken;
    }
}
