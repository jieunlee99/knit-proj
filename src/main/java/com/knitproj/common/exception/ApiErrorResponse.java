package com.knitproj.common.exception;

public record ApiErrorResponse(
        String code,
        String message
) {
}
