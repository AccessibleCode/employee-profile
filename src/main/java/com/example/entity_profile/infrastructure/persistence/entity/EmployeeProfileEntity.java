package com.example.entity_profile.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
import java.util.UUID;

/**
 * JPA Entity — это "как Hibernate видит строку таблицы employee_profiles".
 *
 * Hibernate делает так:
 * 1) Выполняет SQL SELECT
 * 2) Берёт результат (строку)
 * 3) Создаёт объект EmployeeProfileEntity
 * 4) Заполняет поля значениями из колонок
 *
 * Почему entity mutable (@Getter/@Setter), а domain immutable?
 * Hibernate удобно работать с mutable объектами. А доменную модель лучше держать неизменяемой.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "employee_profiles")
public class EmployeeProfileEntity {

    @Id
    @Column(name = "id", nullable = false)
    private UUID id;

    @Column(name = "version_type", nullable = false)
    private String versionType;

    // attributes.*
    @Column(name = "prid", nullable = false)
    private String prid;

    @Column(name = "email", nullable = false)
    private String email;

    @Column(name = "location")
    private String location;

    @Column(name = "acc_type")
    private String accType;

    // relationships.*.data.id
    @Column(name = "person_id")
    private UUID personId;

    @Column(name = "legal_entity_ps_id")
    private UUID legalEntityPsId;

    // meta.*
    @Column(name = "created_at", nullable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @Column(name = "last_modified_by")
    private String lastModifiedBy;
}

