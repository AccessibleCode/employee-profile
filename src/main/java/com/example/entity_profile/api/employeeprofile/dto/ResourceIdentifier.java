package com.example.entity_profile.api.employeeprofile.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * JSON:API resource identifier:
 * { "type": "...", "id": "..." }
 */
@JsonPropertyOrder({"type", "id"})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResourceIdentifier {
    private String type;
    private String id;
}

