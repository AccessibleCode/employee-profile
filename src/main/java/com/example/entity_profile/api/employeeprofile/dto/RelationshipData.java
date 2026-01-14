package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"type", "id"})
@Data
public class RelationshipData {
    private String type;
    private String id;
}

