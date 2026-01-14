package com.example.entity_profile.infrastructure.persistence.adapter;

import com.example.entity_profile.application.port.out.EmployeeProfileRepositoryPort;
import com.example.entity_profile.domain.model.EmployeeProfile;
import com.example.entity_profile.infrastructure.persistence.repository.EmployeeProfileJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

/**
 * Adapter — мост между приложением (port) и инфраструктурой (JPA).
 *
 * Приложение вызывает port.findById(...)
 * Адаптер внутри использует JPA repository и возвращает domain-модель.
 */
@Component
@RequiredArgsConstructor
public class EmployeeProfileRepositoryAdapter implements EmployeeProfileRepositoryPort {

    private final EmployeeProfileJpaRepository jpaRepository;

    @Override
    public Optional<EmployeeProfile> findById(UUID id) {
        return jpaRepository.findById(id).map(EmployeeProfileMapper::toDomain);
    }

    @Override
    public EmployeeProfile save(EmployeeProfile profile) {
        var entity = EmployeeProfileEntityMapper.toEntity(profile);
        var saved = jpaRepository.save(entity);
        return EmployeeProfileMapper.toDomain(saved);
    }
}

