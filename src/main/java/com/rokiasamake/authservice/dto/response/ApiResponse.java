package com.rokiasamake.authservice.dto.response;

import lombok.Builder;

@Builder
public record ApiResponse<T>(

        boolean success,
        String message,
        T data

) {
}