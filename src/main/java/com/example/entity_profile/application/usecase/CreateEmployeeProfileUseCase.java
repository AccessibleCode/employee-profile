package com.example.entity_profile.application.usecase;

import com.example.entity_profile.application.port.out.EmployeeProfileRepositoryPort;
import com.example.entity_profile.domain.model.EmployeeProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Use case: создание employee_profile.
 *
 * Здесь живет правило "сервер владеет id/meta".
 */
@Service
@RequiredArgsConstructor
public class CreateEmployeeProfileUseCase {

    private final EmployeeProfileRepositoryPort repositoryPort;

    @Transactional
    public EmployeeProfile create(EmployeeProfile input) {
        UUID newId = UUID.randomUUID();
        OffsetDateTime now = OffsetDateTime.now();

        EmployeeProfile toSave = new EmployeeProfile(
                newId,
                input.getVersionType(),
                input.getPrid(),
                input.getEmail(),
                input.getLocation(),
                input.getAccType(),
                input.getPersonId(),        // может быть null
                input.getLegalEntityPsId(), // может быть null
                now,
                now,
                "admin"
        );

        return repositoryPort.save(toSave);
    }
}

