package com.dms.core.common.model.api.response;

import lombok.Data;

@Data 
public class ApiPageResponse {
    public int pageNo;
    public int elements;
    public boolean isFirst;
    public boolean isLast;
    public int totalElementsPresent;
}
