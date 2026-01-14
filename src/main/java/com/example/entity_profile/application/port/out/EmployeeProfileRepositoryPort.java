package com.example.entity_profile.application.port.out;

import com.example.entity_profile.domain.model.EmployeeProfile;

import java.util.Optional;
import java.util.UUID;

/**
 * Port (интерфейс), который описывает: "приложению нужно уметь читать EmployeeProfile".
 *
 * Важно:
 * - Здесь мы не говорим "из Postgres" или "из JPA".
 * - Мы просто описываем нужное действие.
 *
 * Это и есть идея Clean Architecture: приложение зависит от интерфейса, а не от базы.
 */
public interface EmployeeProfileRepositoryPort {

    Optional<EmployeeProfile> findById(UUID id);
    EmployeeProfile save(EmployeeProfile profile);
}

