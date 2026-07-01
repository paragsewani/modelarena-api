package com.modelarena.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends ModelArenaException {

    public BadRequestException(String message) {
        super(message, HttpStatus.BAD_REQUEST);
    }
}
