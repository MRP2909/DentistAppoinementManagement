package com.dentistapplication.appointment.exception;

import org.springframework.http.HttpStatus;

public enum ErrorCode {

    APPOINTMENT_ALREADY_EXISTS(HttpStatus.BAD_REQUEST, "APPOINTMENT_ALREADY_EXISTS", "You already have an active appointment."),
    APPOINTMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "APPOINTMENT_NOT_FOUND", "Appointment not found."),
    INVALID_DATE(HttpStatus.BAD_REQUEST, "INVALID_DATE", "Appointment date must be today or in the future."),
    VALIDATION_ERROR(HttpStatus.BAD_REQUEST, "VALIDATION_ERROR", "Validation failed."),
    INTERNAL_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", "Unexpected error occurred.");

    private final HttpStatus status;
    private final String code;
    private final String message;

    ErrorCode(HttpStatus status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }

    public HttpStatus getStatus() { return status; }
    public String getCode() { return code; }
    public String getMessage() { return message; }
}
