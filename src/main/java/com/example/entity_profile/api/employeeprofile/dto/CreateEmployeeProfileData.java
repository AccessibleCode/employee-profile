package com.example.entity_profile.api.employeeprofile.dto;

import com.example.entity_profile.api.employeeprofile.dto.post.EmployeeProfileAttributes;
import com.example.entity_profile.api.employeeprofile.dto.post.EmployeeProfileRelationships;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * POST data в режиме "сервер владеет id/meta".
 * Клиент может прислать:
 * - type (должен быть employee_profile)
 * - version_type
 * - attributes
 * - relationships (опционально)
 */
@JsonPropertyOrder({"type", "versionType", "attributes", "relationships"})
@Data
public class CreateEmployeeProfileData {
    private String type;
    private String versionType; // в JSON будет version_type (из-за snake_case стратегии)
    private EmployeeProfileAttributes attributes;

    /**
     * Опционально: клиент может прислать ссылки на уже известные сущности.
     * Если не прислал - будет null -> связь ставится позже через PATCH.
     */
    private EmployeeProfileRelationships relationships;
}


