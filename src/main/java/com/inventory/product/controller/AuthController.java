
package com.inventory.product.controller;

import com.inventory.product.dto.RegisterRequest;
import com.inventory.product.dto.LoginRequest;
import com.inventory.product.dto.AuthResponse;
import com.inventory.product.service.AuthService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Register a new user")
    @SecurityRequirements
    public Map<String, String> register(

            @Valid @RequestBody RegisterRequest request) {

        return Map.of(
                "message",
                authService.register(request)
        );
    }

    @PostMapping("/login")
    @Operation(summary = "Login and generate JWT")
    @SecurityRequirements
    public AuthResponse login(

            @Valid @RequestBody LoginRequest request) {

        return authService.login(request);
    }
}
