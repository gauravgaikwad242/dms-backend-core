package com.dms.core.common.model.api.response;

import java.time.Instant;

public record ApiErrorResponse(
                boolean success, Instant timestamp,
                int status,
                String error,
                String code,
                String message,
                String path,
                FieldError fieldErrors) {

        public record FieldError(
                        String field,
                        Object rejectedValue,
                        String message) {
        }

}
