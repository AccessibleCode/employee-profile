package com.example.entity_profile.infrastructure.persistence.repository;

import com.example.entity_profile.infrastructure.persistence.entity.EmployeeProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Spring Data JPA Repository — это готовая реализация CRUD.
 *
 * JpaRepository уже содержит методы:
 * - findById
 * - save
 * - deleteById
 * - findAll
 *
 * Spring сам создаст реализацию этого интерфейса во время старта приложения.
 */
public interface EmployeeProfileJpaRepository extends JpaRepository<EmployeeProfileEntity, UUID> {
}
