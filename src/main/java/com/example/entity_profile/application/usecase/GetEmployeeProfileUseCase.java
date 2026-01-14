package com.example.entity_profile.application.usecase;

import com.example.entity_profile.application.port.out.EmployeeProfileRepositoryPort;
import com.example.entity_profile.domain.model.EmployeeProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

import com.example.entity_profile.application.usecase.NotFoundException;


/**
 * Use case — это "сценарий приложения".
 *
 * Тут будет логика:
 * - проверить, что объект найден
 * - в будущем: права доступа, валидация, версии и т.д.
 */
@Service
@RequiredArgsConstructor
public class GetEmployeeProfileUseCase {

    private final EmployeeProfileRepositoryPort repositoryPort;

    public EmployeeProfile getOrThrow(UUID id) {
        return repositoryPort.findById(id)
                .orElseThrow(() -> new NotFoundException("EmployeeProfile not found: " + id));
    }
}

