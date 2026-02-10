package com.example.AIMath.shared.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized Exception", HttpStatus.INTERNAL_SERVER_ERROR),
    USER_EXISTS(1001, "User already exists",HttpStatus.BAD_REQUEST),
    INVALID_KEY(1002, "Invalid message key",HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(1003, "Password must have ≥6 chars with upper, lower, number, and symbol",HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTS(1004, "User does not exist",HttpStatus.NOT_FOUND),
    UNAUTHENTICATED(1005, "User authenticated",HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED(1006, "User is not authorized",HttpStatus.FORBIDDEN),
    INVALID_EMAIL(1007, "Email format is invalid",HttpStatus.BAD_REQUEST),
    INVALID_REFRESH_TOKEN(1008, "Refresh token is invalid or expired",HttpStatus.UNAUTHORIZED),
    INVALID_GRADE(1009, "Grade must be between 1 and 5",HttpStatus.BAD_REQUEST),
    INVALID_OLD_PASSWORD(1010, "Old password is incorrect",HttpStatus.BAD_REQUEST),
    ERROR_FIND_RESOURCE(1011, "There was an error accessing the resource",HttpStatus.INTERNAL_SERVER_ERROR),
    RESOURCE_NOT_FOUND(1012, "Resource not found",HttpStatus.INTERNAL_SERVER_ERROR),
    FIELD_CANNOT_BE_EMPTY(1013, "Field cannot be empty",HttpStatus.BAD_REQUEST),
    INVALID_ASSIGNMENT_TYPE(1014, "Assignment must belong to exactly ONE of Lesson, Chapter, or Grade",HttpStatus.BAD_REQUEST),
    SUBMISSION_ALREADY_SUBMITTED(1015, "Submission has already been submitted",HttpStatus.CONFLICT),
    INVALID_QUESTION_TYPE(1016, "Invalid question type",HttpStatus.INTERNAL_SERVER_ERROR),
    SUBMISSION_TIME_EXCEEDED(1017, "Submission time has exceeded the allowed limit",HttpStatus.UNPROCESSABLE_ENTITY),
    USER_NOT_FOUND(1018, "User not found",HttpStatus.NOT_FOUND),
    ACCESS_DENIED(1019, "Access denied",HttpStatus.FORBIDDEN),
    FILE_PROCESSING_ERROR(1020, "Error processing file",HttpStatus.INTERNAL_SERVER_ERROR),
    EXTERNAL_API_ERROR(1021, "Error occurred while calling external API",HttpStatus.BAD_GATEWAY),
    RESOURCE_ALREADY_EXISTS(1022, "Resource already exists",HttpStatus.CONFLICT),
    INSUFFICIENT_TOKENS(1023, "Insufficient tokens",HttpStatus.PAYMENT_REQUIRED),
    RESOURCE_IS_INACTIVE(1024, "Resource is inactive", HttpStatus.FORBIDDEN),
    INVALID_RESET_TOKEN(1025, "Reset token is invalid or expired",HttpStatus.UNAUTHORIZED);

    private int code;
    private String message;
    private HttpStatusCode statusCode;
    ErrorCode(int code, String message, HttpStatusCode statusCode) {
        this.code = code;
        this.message = message;
        this.statusCode = statusCode;
    }
}
