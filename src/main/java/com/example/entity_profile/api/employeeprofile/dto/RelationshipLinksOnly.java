package com.example.entity_profile.api.employeeprofile.dto;

import com.example.entity_profile.api.employeeprofile.dto.post.RelationshipLinks;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * Relationship без data, только links.
 * Пример: employees -> { "links": { "related": "..." } }
 */
@JsonPropertyOrder({"links"})
@Data
public class RelationshipLinksOnly {
    private RelationshipLinks links;
}

