package com.example.entity_profile.api.error;

import lombok.Data;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"status", "title", "detail"})
@Data
public class ApiErrorItem {
    private String status; // "404"
    private String title;  // коротко
    private String detail; // подробнее
}

