package com.rokiasamake.authservice.dto.response;

import com.rokiasamake.authservice.enums.Role;

import java.util.UUID;

public record MembreResponse(

        UUID id,
        String firstName,
        String lastName,
        String email,
        Role role,
        Boolean enabled,
        Boolean accountLocked,
        Boolean profileCompleted

) {}