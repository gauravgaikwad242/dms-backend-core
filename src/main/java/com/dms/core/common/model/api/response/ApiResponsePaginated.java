package com.dms.core.common.model.api.response;

import java.util.List;

import org.springframework.data.domain.Page;

import lombok.Data;

@Data
public class ApiResponsePaginated<Dto> extends ApiResponse<List<Dto>> {

    private ApiPageResponse<?> page;

    public ApiResponsePaginated(Page<?> page, List<Dto> data) {
        super(data);
        this.page = new ApiPageResponse<>(page);
    }

    @Data
    public class ApiPageResponse<T> {

        private int pageNo;
        private int elements;

        private boolean isFirst;
        private boolean isLast;

        private long totalElementsPresent;
        private long totalPagesPresent;

        public ApiPageResponse(Page<T> page) {

            this.pageNo = page.getNumber();
            this.elements = page.getNumberOfElements();
            this.isFirst = page.isFirst();
            this.isLast = page.isLast();
            this.totalElementsPresent = page.getTotalElements();
            this.totalPagesPresent = page.getTotalPages();

        }

    }
}
