package com.rokiasamake.authservice.controller;

import com.rokiasamake.authservice.dto.request.LoginRequest;
import com.rokiasamake.authservice.dto.request.RegisterRequest;
import com.rokiasamake.authservice.dto.response.ApiResponse;
import com.rokiasamake.authservice.dto.response.AuthResponse;
import com.rokiasamake.authservice.dto.response.MembreResponse;
import com.rokiasamake.authservice.service.interfaces.AuthenticationService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "🔐 Authentication API",
        description = "Gestion de l'inscription, de la connexion et du membre authentifié."
)
@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ApiResponse<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return authenticationService.register(request);
    }

    @PostMapping("/login")
    public ApiResponse<AuthResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return authenticationService.login(request);
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "Bearer Authentication")
    public ApiResponse<MembreResponse> getCurrentMember() {

        return authenticationService.getCurrentMember();
    }

}