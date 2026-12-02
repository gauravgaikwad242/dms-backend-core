package com.dms.core.common.model.api.request;

import lombok.Data;

@Data 
public class ApiPageRequest extends ApiRequestBase {

    public Integer pageNo = 0;
    public Integer limit = 10; 

}
