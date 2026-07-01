package com.modelarena.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends ModelArenaException {

    public ResourceNotFoundException(String resource, Object identifier) {
        super("%s not found with identifier: %s".formatted(resource, identifier), HttpStatus.NOT_FOUND);
    }

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
