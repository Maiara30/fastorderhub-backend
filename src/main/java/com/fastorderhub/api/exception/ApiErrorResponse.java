package com.fastorderhub.api.exception;

import java.time.OffsetDateTime;
import java.util.List;

public record ApiErrorResponse(
        String error,
        String message,
        List<ApiFieldError> details,
        OffsetDateTime timestamp,
        String path,
        String requestId
) {}
