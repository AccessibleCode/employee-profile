package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"links"})
@Data
public class RelationshipEmployees {
    private RelationshipLinks links;
}

