package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"related"})
@Data
public class RelationshipLinks {
    private String related;
}

