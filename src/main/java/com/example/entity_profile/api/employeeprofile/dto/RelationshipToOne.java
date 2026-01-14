package com.example.entity_profile.api.employeeprofile.dto;

import com.example.entity_profile.api.employeeprofile.dto.post.RelationshipLinks;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * JSON:API relationship to-one:
 * {
 *   "data": { "type": "...", "id": "..." } | null,
 *   "links": { ... } (в request links можно не присылать)
 * }
 */
@JsonPropertyOrder({"data", "links"})
@Data
public class RelationshipToOne {
    private ResourceIdentifier data; // может быть null
    private RelationshipLinks links;  // для request обычно null, для response заполняем
}

