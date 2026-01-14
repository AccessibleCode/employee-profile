package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Корневой объект ответа.
 * В JSON:API ответ обычно содержит ключ "data".
 */
@JsonPropertyOrder({"data"})
@Data
public class EmployeeProfileResponse {
    private EmployeeProfileData data;
}

