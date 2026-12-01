package com.dms.core.common.model.api.request;

import java.util.Map;

import org.springframework.data.domain.Sort;

public class ApiPaginationSortRequest extends ApiPageRequest {

    public String simpleSortField;
    public Sort.Direction simpleSortDirection;
    
    public Map<String, Integer> sortFieldPriorityMap;
    public Map<String, Sort.Direction> sortFieldDirectionMap;

}
