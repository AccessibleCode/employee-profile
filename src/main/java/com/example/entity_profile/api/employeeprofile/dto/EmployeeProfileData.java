package com.example.entity_profile.api.employeeprofile.dto;

import lombok.Data;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({
        "type",
        "id",
        "versionType",
        "attributes",
        "links",
        "relationships",
        "meta"
})

@Data
public class EmployeeProfileData {

    /**
     * JSON:API type — константа для ресурса.
     * В контракте: "employee_profile"
     */
    private String type;

    /** id ресурса (UUID строкой) */
    private String id;

    /** поле version_type лежит рядом с attributes (как в твоём примере) */
    private String versionType;

    private EmployeeProfileAttributes attributes;
    private EmployeeProfileLinks links;
    private EmployeeProfileRelationships relationships;
    private EmployeeProfileMeta meta;
}

