package com.knitproj.common.exception;

import com.knitproj.yarn.exception.YarnProductNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(YarnProductNotFoundException.class)
    public ResponseEntity<ApiErrorResponse> handleYarnProductNotFound(
            YarnProductNotFoundException exception
    ) {
        ApiErrorResponse response = new ApiErrorResponse(
                "YARN_PRODUCT_NOT_FOUND",
                exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }
}
