package com.example.entity_profile.api.employeeprofile;

import com.example.entity_profile.api.employeeprofile.dto.CreateEmployeeProfileRequest;
import com.example.entity_profile.domain.model.EmployeeProfile;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Mapper: API request -> domain.
 *
 * Важно:
 * - Мы здесь НЕ генерим id/meta (это правило системы, оно в use case)
 * - Мы достаем то, что прислал клиент (attributes + optional relationships)
 */
@Component
public class CreateEmployeeProfileRequestMapper {

    public EmployeeProfile toDomain(CreateEmployeeProfileRequest request) {
        if (request == null || request.getData() == null) {
            throw new IllegalArgumentException("Request body must contain 'data'");
        }

        var data = request.getData();

        if (!"employee_profile".equals(data.getType())) {
            throw new IllegalArgumentException("data.type must be 'employee_profile'");
        }

        if (data.getAttributes() == null) {
            throw new IllegalArgumentException("data.attributes is required");
        }

        UUID personId = null;
        UUID legalEntityPsId = null;

        if (data.getRelationships() != null) {
            // person.id
            if (data.getRelationships().getPerson() != null
                    && data.getRelationships().getPerson().getData() != null
                    && data.getRelationships().getPerson().getData().getId() != null) {
                personId = UUID.fromString(data.getRelationships().getPerson().getData().getId());
            }

            // legal_entity_ps.id
            if (data.getRelationships().getLegalEntityPs() != null
                    && data.getRelationships().getLegalEntityPs().getData() != null
                    && data.getRelationships().getLegalEntityPs().getData().getId() != null) {
                legalEntityPsId = UUID.fromString(data.getRelationships().getLegalEntityPs().getData().getId());
            }
        }

        var attrs = data.getAttributes();

        return new EmployeeProfile(
                null,                  // id генерит сервер
                data.getVersionType(),
                attrs.getPrid(),
                attrs.getEmail(),
                attrs.getLocation(),
                attrs.getAccType(),
                personId,              // nullable
                legalEntityPsId,       // nullable
                null,                  // createdAt ставит сервер
                null,                  // updatedAt ставит сервер
                null                   // lastModifiedBy ставит сервер
        );
    }
}


