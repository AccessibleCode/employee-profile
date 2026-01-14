package com.example.entity_profile.api.error;

import com.example.entity_profile.application.usecase.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Единая точка, где мы решаем:
 * - какой HTTP статус вернуть
 * - как выглядит тело ошибки
 *
 * Контроллеры остаются "чистыми": без try/catch.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleNotFound(NotFoundException ex) {
        ApiErrorItem item = new ApiErrorItem();
        item.setStatus("404");
        item.setTitle("Resource not found");
        item.setDetail(ex.getMessage());

        ApiErrorResponse resp = new ApiErrorResponse();
        resp.setErrors(List.of(item));

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(resp);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiErrorResponse> handleAny(Exception ex) {
        ApiErrorItem item = new ApiErrorItem();
        item.setStatus("500");
        item.setTitle("Internal server error");
        item.setDetail(ex.getClass().getSimpleName() + ": " + ex.getMessage());

        ApiErrorResponse resp = new ApiErrorResponse();
        resp.setErrors(List.of(item));

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(resp);
    }
}
