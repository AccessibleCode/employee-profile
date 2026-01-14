package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"prid", "email", "location", "accType"})
@Data
public class EmployeeProfileAttributes {
    private String prid;
    private String email;
    private String location;
    private String accType; // в JSON будет accType, ниже покажу как сделать acc_type
}

