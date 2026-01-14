package com.example.entity_profile.application.usecase;

/**
 * Бросаем это исключение, когда ресурс не найден.
 *
 * Почему отдельный класс:
 * - чтобы контроллер/handler отличал "404" от других ошибок.
 * - это чище, чем IllegalArgumentException.
 */
public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super(message);
    }
}

