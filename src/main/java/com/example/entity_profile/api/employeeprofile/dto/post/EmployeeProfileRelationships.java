package com.example.entity_profile.api.employeeprofile.dto.post;

import com.example.entity_profile.api.employeeprofile.dto.RelationshipLinksOnly;
import com.example.entity_profile.api.employeeprofile.dto.RelationshipToOne;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * Relationships в employee_profile.
 * Для POST нам важны person и legal_entity_ps.
 * employees - в POST не обязателен, но структура может присутствовать в ответах.
 */
@JsonPropertyOrder({"person", "employees", "legal_entity_ps"})
@Data
public class EmployeeProfileRelationships {

    private RelationshipToOne person;
    private RelationshipLinksOnly employees;

    @JsonProperty("legal_entity_ps")
    private RelationshipToOne legalEntityPs;
}

