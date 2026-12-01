package com.dms.core.application.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.service.ApplicationServiceImpl;
import com.dms.core.common.exception.EntityAlreadyExistException;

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

    @PostMapping("create")
    public ApplicationDto createApplication(@RequestBody ApplicationDto application) {
        return this.applicationService.createApplication(application);
    }
}
