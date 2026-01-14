package com.example.entity_profile.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Строит ссылки для JSON:API.
 *
 * Почему это отдельный класс:
 * - чтобы не размазывать строковые конкатенации по контроллерам/мапперам
 * - чтобы централизованно менять baseUrl/пути
 */
@Component
public class LinkFactory {

    private final String baseUrl;

    public LinkFactory(@Value("${app.api.base-url}") String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public String employeeProfileSelf(UUID profileId) {
        return baseUrl + "/employee-profiles/" + profileId;
    }

    public String employeeProfileEmployeesRelated(UUID profileId) {
        return baseUrl + "/employee-profiles/" + profileId + "/employees/";
    }

    public String personRelated(UUID personId) {
        // В монолите это может стать локальным endpoint, но формат оставим как в контракте:
        return baseUrl + "/dictionaries/people-service/persons/" + personId;
    }

    public String legalEntityRelated(UUID legalEntityId) {
        return baseUrl + "/dictionaries/people-service/legal-entities/" + legalEntityId;
    }
}

