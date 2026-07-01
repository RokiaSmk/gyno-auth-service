package com.rokiasamake.authservice.controller;

import com.rokiasamake.authservice.dto.response.InternalUserResponse;
import com.rokiasamake.authservice.service.interfaces.AuthenticationService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Tag(
        name = "⚙️ Internal API",
        description = "API interne utilisée uniquement pour la communication entre microservices."
)
@RestController
@RequestMapping("/api/v1/internal/users")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class InternalUserController {

    private final AuthenticationService service;

    @GetMapping("/{memberId}")
    public InternalUserResponse getMember(
            @PathVariable UUID memberId) {

        return service.getMemberById(memberId);
    }

}