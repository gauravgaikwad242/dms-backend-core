package com.dms.core.application.controller.application_package;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dms.core.application.dto.application_package.ApplicationPackageGitDto;
import com.dms.core.application.service.application_package.ApplicationPackageGitServiceImpl;
import com.dms.core.common.model.api.request.ApiPageRequest;
import com.dms.core.common.model.api.response.ApiResponse;
import com.dms.core.common.model.api.response.ApiResponsePaginated;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/package/git")
public class ApplicationPackageGitController {
    private final ApplicationPackageGitServiceImpl applicationPackageGitService;

    public ApplicationPackageGitController(ApplicationPackageGitServiceImpl applicationPackageGitService) {
        this.applicationPackageGitService = applicationPackageGitService;
    }

    @PostMapping("create")
    public ApiResponse<ApplicationPackageGitDto> createApplication(@RequestBody @Valid  ApplicationPackageGitDto applicationPackageGitDto) {
        return new ApiResponse<>(this.applicationPackageGitService.save(applicationPackageGitDto));
    }

    @PostMapping("find")
    public ApiResponsePaginated<ApplicationPackageGitDto> listApplicationPackages(@RequestBody ApiPageRequest request) {
        return this.applicationPackageGitService.listApplicationPackages(request);
    }

}
