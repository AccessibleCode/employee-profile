package com.example.entity_profile.infrastructure.persistence.adapter;

import com.example.entity_profile.domain.model.EmployeeProfile;
import com.example.entity_profile.infrastructure.persistence.entity.EmployeeProfileEntity;

/**
 * Mapper — это "переводчик" между слоями.
 *
 * Зачем он нужен?
 * - JPA Entity привязана к БД и Hibernate
 * - Domain модель чистая и удобная для бизнес-логики
 *
 * Мы НЕ хотим таскать JPA Entity наружу, поэтому переводим в domain.
 */
public final class EmployeeProfileMapper {

    private EmployeeProfileMapper() {
        // утилитный класс: не создаём экземпляры
    }

    public static EmployeeProfile toDomain(EmployeeProfileEntity e) {
        return new EmployeeProfile(
                e.getId(),
                e.getVersionType(),
                e.getPrid(),
                e.getEmail(),
                e.getLocation(),
                e.getAccType(),
                e.getPersonId(),
                e.getLegalEntityPsId(),
                e.getCreatedAt(),
                e.getUpdatedAt(),
                e.getLastModifiedBy()
        );
    }
}

