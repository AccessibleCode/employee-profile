package com.example.entity_profile.api.employeeprofile;

import com.example.entity_profile.api.LinkFactory;
import com.example.entity_profile.api.employeeprofile.dto.*;
import com.example.entity_profile.domain.model.EmployeeProfile;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * Маппер собирает JSON:API response из доменной модели.
 *
 * Важно: контроллер должен быть "тонким":
 * - получить domain-объект из use case
 * - вызвать mapper
 * - вернуть response
 */
@Component
@RequiredArgsConstructor
public class EmployeeProfileResponseMapper {

    private final LinkFactory linkFactory;

    public EmployeeProfileResponse toResponse(EmployeeProfile profile) {
        EmployeeProfileResponse response = new EmployeeProfileResponse();

        EmployeeProfileData data = new EmployeeProfileData();
        data.setType("employee_profile");
        data.setId(profile.getId().toString());
        data.setVersionType(profile.getVersionType());

        // attributes
        EmployeeProfileAttributes attrs = new EmployeeProfileAttributes();
        attrs.setPrid(profile.getPrid());
        attrs.setEmail(profile.getEmail());
        attrs.setLocation(profile.getLocation());
        attrs.setAccType(profile.getAccType());
        data.setAttributes(attrs);

        // links.self
        EmployeeProfileLinks links = new EmployeeProfileLinks();
        links.setSelf(linkFactory.employeeProfileSelf(profile.getId()));
        data.setLinks(links);

        // relationships
        EmployeeProfileRelationships rel = new EmployeeProfileRelationships();

        // person relationship (data + related link)
        RelationshipPerson person = new RelationshipPerson();
        if (profile.getPersonId() != null) {
            RelationshipData personData = new RelationshipData();
            personData.setType("ps_person");
            personData.setId(profile.getPersonId().toString());
            person.setData(personData);

            RelationshipLinks personLinks = new RelationshipLinks();
            personLinks.setRelated(linkFactory.personRelated(profile.getPersonId()));
            person.setLinks(personLinks);
        }
        rel.setPerson(person);

        // employees relationship (only related link)
        RelationshipEmployees employees = new RelationshipEmployees();
        RelationshipLinks employeesLinks = new RelationshipLinks();
        employeesLinks.setRelated(linkFactory.employeeProfileEmployeesRelated(profile.getId()));
        employees.setLinks(employeesLinks);
        rel.setEmployees(employees);

        // legal_entity_ps relationship (data + related link)
        RelationshipLegalEntityPs legal = new RelationshipLegalEntityPs();
        if (profile.getLegalEntityPsId() != null) {
            RelationshipData legalData = new RelationshipData();
            legalData.setType("legal_entity_ps");
            legalData.setId(profile.getLegalEntityPsId().toString());
            legal.setData(legalData);

            RelationshipLinks legalLinks = new RelationshipLinks();
            legalLinks.setRelated(linkFactory.legalEntityRelated(profile.getLegalEntityPsId()));
            legal.setLinks(legalLinks);
        }
        rel.setLegalEntityPs(legal);

        data.setRelationships(rel);

        // meta
        EmployeeProfileMeta meta = new EmployeeProfileMeta();
        meta.setCreatedAt(profile.getCreatedAt());
        meta.setUpdatedAt(profile.getUpdatedAt());
        meta.setLastModifiedBy(profile.getLastModifiedBy());
        data.setMeta(meta);

        response.setData(data);
        return response;
    }
}

