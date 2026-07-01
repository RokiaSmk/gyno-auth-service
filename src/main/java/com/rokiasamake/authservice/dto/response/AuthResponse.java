package com.rokiasamake.authservice.dto.response;

public record AuthResponse(

        String token,
        String tokenType,
        MembreResponse membre

) {}