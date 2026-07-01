package com.rokiasamake.authservice.mapper;

import com.rokiasamake.authservice.dto.request.RegisterRequest;
import com.rokiasamake.authservice.dto.response.InternalUserResponse;
import com.rokiasamake.authservice.dto.response.MembreResponse;
import com.rokiasamake.authservice.entity.Membre;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface MembreMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "accountLocked", ignore = true)
    @Mapping(target = "profileCompleted", ignore = true)
    Membre toEntity(RegisterRequest request);

    MembreResponse toResponse(Membre membre);
    InternalUserResponse toInternalResponse(Membre membre);

}