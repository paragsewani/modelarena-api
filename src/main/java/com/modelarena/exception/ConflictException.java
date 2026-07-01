package com.modelarena.exception;

import org.springframework.http.HttpStatus;

public class ConflictException extends ModelArenaException {

    public ConflictException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}
