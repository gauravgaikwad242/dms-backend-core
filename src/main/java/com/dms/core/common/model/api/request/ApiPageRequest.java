package com.dms.core.common.model.api.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data 
public class ApiPageRequest extends ApiRequestBase {

    @NotBlank 
    public Integer pageNo;

    @NotBlank 
    public Integer limit; 

}
