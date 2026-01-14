package com.example.entity_profile.api.employeeprofile.dto;


import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"self"})
@Data
public class EmployeeProfileLinks {
    private String self;
}

