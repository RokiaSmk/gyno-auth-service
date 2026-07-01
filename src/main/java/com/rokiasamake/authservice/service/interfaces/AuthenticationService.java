package com.rokiasamake.authservice.service.interfaces;

import com.rokiasamake.authservice.dto.request.LoginRequest;
import com.rokiasamake.authservice.dto.request.RegisterRequest;
import com.rokiasamake.authservice.dto.response.ApiResponse;
import com.rokiasamake.authservice.dto.response.AuthResponse;
import com.rokiasamake.authservice.dto.response.InternalUserResponse;
import com.rokiasamake.authservice.dto.response.MembreResponse;

import java.util.UUID;

public interface AuthenticationService {

    ApiResponse<AuthResponse> register(RegisterRequest request);

    ApiResponse<AuthResponse> login(LoginRequest request);

    ApiResponse<MembreResponse> getCurrentMember();
    InternalUserResponse getMemberById(UUID memberId);

}