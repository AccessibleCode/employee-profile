package com.example.entity_profile.infrastructure.persistence.adapter;

import com.example.entity_profile.domain.model.EmployeeProfile;
import com.example.entity_profile.infrastructure.persistence.entity.EmployeeProfileEntity;

/**
 * Mapper для записи в БД.
 *
 * Domain -> JPA Entity
 *
 * Почему отдельный класс:
 * - чтобы не смешивать направления
 * - чтобы было очевидно, где запись, а где чтение
 */
public final class EmployeeProfileEntityMapper {

    private EmployeeProfileEntityMapper() {
    }

    public static EmployeeProfileEntity toEntity(EmployeeProfile d) {
        EmployeeProfileEntity e = new EmployeeProfileEntity();

        e.setId(d.getId());
        e.setVersionType(d.getVersionType());
        e.setPrid(d.getPrid());
        e.setEmail(d.getEmail());
        e.setLocation(d.getLocation());
        e.setAccType(d.getAccType());

        e.setPersonId(d.getPersonId());
        e.setLegalEntityPsId(d.getLegalEntityPsId());

        e.setCreatedAt(d.getCreatedAt());
        e.setUpdatedAt(d.getUpdatedAt());
        e.setLastModifiedBy(d.getLastModifiedBy());

        return e;
    }
}

