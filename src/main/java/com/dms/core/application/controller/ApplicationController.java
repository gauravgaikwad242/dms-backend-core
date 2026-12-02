package com.dms.core.application.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.entity.Application;
import com.dms.core.application.service.ApplicationServiceImpl;
import com.dms.core.common.model.api.request.ApiPageRequest;
import com.dms.core.common.model.api.response.ApiResponse;
import com.dms.core.common.model.api.response.ApiResponsePaginated;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

    private ApplicationServiceImpl applicationService;

    public ApplicationController(ApplicationServiceImpl applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("{\"message\": \"Application API is working!\"}");
    }

    @GetMapping("find/{id}")
    public ApiResponse<ApplicationDto> findById(@PathVariable("id") UUID id) {
        return new ApiResponse<>(this.applicationService.findById(id));
    }

    @PostMapping("find")
    public ApiResponsePaginated<ApplicationDto> listApplications(@RequestBody ApiPageRequest request) {
        return this.applicationService.listApplications(request);
    }

    @PostMapping("create")
    public ApiResponse<ApplicationDto> createApplication(@RequestBody ApplicationDto application) {
        return new ApiResponse<>(this.applicationService.createApplication(application));
    }

    @PutMapping("update")
    public ApiResponse<ApplicationDto> updateApplication(@RequestBody ApplicationDto application) {
        return new ApiResponse<>(this.applicationService.update(application));
    }


}
