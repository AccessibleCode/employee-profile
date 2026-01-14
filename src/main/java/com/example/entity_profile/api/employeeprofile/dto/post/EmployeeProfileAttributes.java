package com.example.entity_profile.api.employeeprofile.dto.post;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

/**
 * Атрибуты employee_profile.
 * Поля должны совпадать с контрактом 1-в-1.
 */
@JsonPropertyOrder({"prid", "email", "location", "acc_type"})
@Data
public class EmployeeProfileAttributes {

    private String prid;
    private String email;
    private String location;

    @JsonProperty("acc_type")
    private String accType;
}

