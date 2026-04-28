package com.fastorderhub.api.exception;

import org.springframework.http.HttpStatus;
import java.util.List;

public class ApiException extends RuntimeException {
    private final HttpStatus status;
    private final String error;
    private final List<ApiFieldError> details;

    public ApiException(HttpStatus status, String error, String message) {
        this(status, error, message, List.of());
    }

    public ApiException(HttpStatus status, String error, String message, List<ApiFieldError> details) {
        super(message);
        this.status = status;
        this.error = error;
        this.details = details;
    }

    public HttpStatus getStatus() { return status; }
    public String getError() { return error; }
    public List<ApiFieldError> getDetails() { return details; }
}
