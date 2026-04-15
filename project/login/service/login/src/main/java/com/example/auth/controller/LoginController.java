package com.example.auth.controller;


import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auth.dto.ErrorResponse;
import com.example.auth.dto.LoginRequest;
import com.example.auth.exception.AuthException;
import com.example.auth.service.AuthService;

@RestController
@RequestMapping("/api")
public class LoginController {

    private final AuthService authService;

    public LoginController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping(value = "/login",
    consumes = "application/json",
    produces = "application/json")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            authService.login(req.getUsername(), req.getPassword());
            return ResponseEntity.ok().build();
        } catch (AuthException e) {
            return ResponseEntity
                    .badRequest()
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(new ErrorResponse(e.getField(), e.getMessage()));
        }
    }
}
