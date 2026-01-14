package com.example.entity_profile.api.employeeprofile;

import com.example.entity_profile.api.employeeprofile.dto.CreateEmployeeProfileRequest;
import com.example.entity_profile.api.employeeprofile.dto.EmployeeProfileResponse;
import com.example.entity_profile.application.usecase.CreateEmployeeProfileUseCase;
import com.example.entity_profile.application.usecase.GetEmployeeProfileUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

/**
 * Controller = HTTP слой.
 * Он не должен содержать бизнес-правил, только:
 * - распарсить запрос
 * - вызвать use case
 * - вернуть response
 */
@RestController
@RequiredArgsConstructor
@RequestMapping("/employee-profiles")
public class EmployeeProfileController {

    private final GetEmployeeProfileUseCase getUseCase;
    private final CreateEmployeeProfileUseCase createUseCase;

    private final CreateEmployeeProfileRequestMapper createRequestMapper;
    private final EmployeeProfileResponseMapper responseMapper;

    @GetMapping("/{id}")
    public EmployeeProfileResponse getById(@PathVariable UUID id) {
        var profile = getUseCase.getOrThrow(id);
        return responseMapper.toResponse(profile);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EmployeeProfileResponse create(@RequestBody CreateEmployeeProfileRequest request) {
        var input = createRequestMapper.toDomain(request);
        var created = createUseCase.create(input);
        return responseMapper.toResponse(created);
    }
}


