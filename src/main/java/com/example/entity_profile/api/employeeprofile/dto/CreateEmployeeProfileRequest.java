package com.example.entity_profile.api.employeeprofile.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * POST body в стиле JSON:API:
 * {
 *   "data": { ... }
 * }
 */
@JsonPropertyOrder({"data"})
@Data
public class CreateEmployeeProfileRequest {
    private CreateEmployeeProfileData data;
}

