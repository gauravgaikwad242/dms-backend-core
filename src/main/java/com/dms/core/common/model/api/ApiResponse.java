package com.dms.core.common.model.api;

import lombok.Data;

@Data 
public class ApiResponse<R> {
    private boolean success;
    private R data;
    private String message;
}
