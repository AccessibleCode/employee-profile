package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;

import java.time.OffsetDateTime;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"createdAt", "updatedAt", "lastModifiedBy"})
@Data
public class EmployeeProfileMeta {
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private String lastModifiedBy;
}

