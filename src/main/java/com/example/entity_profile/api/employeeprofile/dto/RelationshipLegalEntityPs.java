package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"data", "links"})
@Data
public class RelationshipLegalEntityPs {
    private RelationshipData data;
    private RelationshipLinks links;
}

