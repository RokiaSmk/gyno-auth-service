package com.rokiasamake.authservice.repository;

import com.rokiasamake.authservice.entity.Membre;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MembreRepository extends JpaRepository<Membre, UUID> {

    Optional<Membre> findByEmail(String email);

    boolean existsByEmail(String email);

}