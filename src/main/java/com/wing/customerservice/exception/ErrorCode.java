package com.wing.customerservice.exception;
import org.springframework.http.HttpStatus;
import lombok.Getter;

@Getter
public enum ErrorCode {

    // 400
    INVALID_INPUT(HttpStatus.BAD_REQUEST, "CODE-001", "Invalid input value"),
    MISSING_PARAMETER(HttpStatus.BAD_REQUEST, "CODE-002", "Required parameter is missing"),
    // 403
    BAD_REQUEST(HttpStatus.BAD_REQUEST, "ACC-002","Reject request for ACCOUNT"),
    //404
    DUPLICATE_RESOURCE(HttpStatus.CONFLICT, "CODE-003", "Resource already exists"),
    // 409
    CUSTOMER_NOT_FOUND(HttpStatus.NOT_FOUND, "CUS-001", "CUSTOMER not found"),
    STATUS_UNCHANGED(HttpStatus.CONFLICT, "CODE-003", "STATUS UNCHANGED"),

    // 500
    SERVER_DOWN(HttpStatus.SERVICE_UNAVAILABLE, "SER-002", "Service is unavailable"),

    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "SER-001", "Internal server error");
    private final HttpStatus status;
    private final String code;
    private final String message;

    ErrorCode(HttpStatus status, String code, String message) {
        this.status = status;
        this.code = code;
        this.message = message;
    }
}