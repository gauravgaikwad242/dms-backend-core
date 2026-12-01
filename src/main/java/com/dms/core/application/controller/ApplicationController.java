package com.dms.core.application.controller;

import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.service.ApplicationServiceImpl;
import com.dms.core.common.model.api.request.ApiPageRequest;

@RestController
@RequestMapping("/api/application")
public class ApplicationController {

    private ApplicationServiceImpl applicationService;

    public ApplicationController(ApplicationServiceImpl applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("/test")
    public ResponseEntity<String> test() {
        return ResponseEntity.ok("{\"message\": \"Application API is working!\"}");
    }

    @GetMapping("/find/{id}")
    public ApplicationDto findById(@PathVariable("id") UUID id) {
        return this.applicationService.findById(id); 
    }

    public void listApplications(@RequestBody ApiPageRequest request) {
        
    }

    @PostMapping("create")
    public ApplicationDto createApplication(@RequestBody ApplicationDto application) {
        return this.applicationService.createApplication(application);
    }


}
