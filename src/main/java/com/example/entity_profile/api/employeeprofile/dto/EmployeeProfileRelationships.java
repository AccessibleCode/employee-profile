package com.example.entity_profile.api.employeeprofile.dto;


import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"person", "employees", "legalEntityPs"})
@Data
public class EmployeeProfileRelationships {
    private RelationshipPerson person;
    private RelationshipEmployees employees;
    private RelationshipLegalEntityPs legalEntityPs; // в JSON будет legalEntityPs, ниже сделаем legal_entity_ps
}

