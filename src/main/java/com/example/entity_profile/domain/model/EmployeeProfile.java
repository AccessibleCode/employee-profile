package com.example.entity_profile.domain.model;


import lombok.Value;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * Domain-модель (чистая бизнес-модель).
 *
 * Важно:
 * - Тут НЕТ аннотаций JPA.
 * - Эта модель не знает о базе данных и Spring.
 * - Это "идеальный" объект предметной области, который удобно использовать в use case.
 *
 * Value?
 * Это Lombok-аннотация для “immutable” объекта (все поля final). Для чтения это супер: меньше багов.
 */
@Value
public class EmployeeProfile {
    UUID id;
    String versionType;

    String prid;
    String email;
    String location;
    String accType;

    UUID personId;
    UUID legalEntityPsId;

    OffsetDateTime createdAt;
    OffsetDateTime updatedAt;
    String lastModifiedBy;
}

