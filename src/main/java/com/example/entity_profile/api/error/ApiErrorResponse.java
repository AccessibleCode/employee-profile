package com.example.entity_profile.api.error;

import lombok.Data;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Минимальный формат JSON:API errors.
 */


@JsonPropertyOrder({"errors"})
@Data
public class ApiErrorResponse {
    private List<ApiErrorItem> errors;
}

