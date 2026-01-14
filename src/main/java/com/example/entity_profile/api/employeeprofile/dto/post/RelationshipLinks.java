package com.example.entity_profile.api.employeeprofile.dto.post;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JSON:API links объект.
 */
@JsonPropertyOrder({"self", "related"})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RelationshipLinks {
    private String self;
    private String related;
}

