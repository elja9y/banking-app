package com.github.elja9y.banking.exception;

import org.springframework.http.HttpStatus;

public class AccountException extends RuntimeException {
    public final String errorCode;
    public final HttpStatus status;

    public AccountException(String message, String errorCode, HttpStatus status) {
        super(message);
        this.errorCode = errorCode;
        this.status = status;
    }
}