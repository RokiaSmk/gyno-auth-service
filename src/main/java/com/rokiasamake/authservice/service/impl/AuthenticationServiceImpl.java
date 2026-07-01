package com.rokiasamake.authservice.service.impl;

import com.rokiasamake.authservice.dto.request.LoginRequest;
import com.rokiasamake.authservice.dto.request.RegisterRequest;
import com.rokiasamake.authservice.dto.response.ApiResponse;
import com.rokiasamake.authservice.dto.response.AuthResponse;
import com.rokiasamake.authservice.dto.response.InternalUserResponse;
import com.rokiasamake.authservice.dto.response.MembreResponse;
import com.rokiasamake.authservice.entity.Membre;
import com.rokiasamake.authservice.enums.Role;
import com.rokiasamake.authservice.exception.EmailAlreadyExistsException;
import com.rokiasamake.authservice.exception.InvalidCredentialsException;
import com.rokiasamake.authservice.exception.PasswordMismatchException;
import com.rokiasamake.authservice.mapper.MembreMapper;
import com.rokiasamake.authservice.repository.MembreRepository;
import com.rokiasamake.authservice.security.jwt.JwtService;
import com.rokiasamake.authservice.service.interfaces.AuthenticationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImpl implements AuthenticationService {

    private final MembreRepository membreRepository;
    private final MembreMapper membreMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public ApiResponse<AuthResponse> register(RegisterRequest request) {

        if (membreRepository.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException("Cet email est déjà utilisé.");
        }

        if (!request.password().equals(request.confirmPassword())) {
            throw new PasswordMismatchException("Les mots de passe ne correspondent pas.");
        }

        Membre membre = membreMapper.toEntity(request);

        membre.setPassword(passwordEncoder.encode(request.password()));
        membre.setRole(Role.ROLE_USER);

        Membre savedMembre = membreRepository.save(membre);

        String token = jwtService.generateToken(savedMembre);

        return ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Inscription réussie.")
                .data(
                        new AuthResponse(
                                token,
                                "Bearer",
                                membreMapper.toResponse(savedMembre)
                        )
                )
                .build();
    }

    @Override
    public ApiResponse<AuthResponse> login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.email(),
                        request.password()
                )
        );

        Membre membre = membreRepository.findByEmail(request.email())
                .orElseThrow(() ->
                        new InvalidCredentialsException("Email ou mot de passe incorrect."));

        String token = jwtService.generateToken(membre);

        return ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Connexion réussie.")
                .data(
                        new AuthResponse(
                                token,
                                "Bearer",
                                membreMapper.toResponse(membre)
                        )
                )
                .build();
    }

    @Override
    public ApiResponse<MembreResponse> getCurrentMember() {

        Membre membre = (Membre) SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        return ApiResponse.<MembreResponse>builder()
                .success(true)
                .message("Membre récupéré avec succès.")
                .data(membreMapper.toResponse(membre))
                .build();
    }
    @Override
    public InternalUserResponse getMemberById(UUID memberId) {

        Membre membre = membreRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Membre introuvable."));

        return membreMapper.toInternalResponse(membre);
    }
}