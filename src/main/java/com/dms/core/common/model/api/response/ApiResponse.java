package com.dms.core.common.model.api.response;

import java.util.List;

import lombok.Data;

@Data 
public class ApiResponse<R> {
    private boolean success = true;
    private R data;
    private String message;

    public ApiResponse(R data) {
        this.data = data;
    }
}
