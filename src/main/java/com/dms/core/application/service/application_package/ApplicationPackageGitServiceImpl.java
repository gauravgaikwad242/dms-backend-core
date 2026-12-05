package com.dms.core.application.service.application_package;

import java.util.List;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dms.core.application.dto.application_package.ApplicationPackageGitDto;
import com.dms.core.application.entity.Application;
import com.dms.core.application.entity.application_package.ApplicationPackageGit;
import com.dms.core.application.mapper.application_package.ApplicationPackageGitMapper;
import com.dms.core.application.repository.ApplicationRepository;
import com.dms.core.application.repository.application_package.ApplicationPackageGitRepository;
import com.dms.core.application.service.BaseService;
import com.dms.core.common.exception.EntityNotFoundException;
import com.dms.core.common.model.api.request.ApiPageRequest;
import com.dms.core.common.model.api.response.ApiResponsePaginated;

@Service
public class ApplicationPackageGitServiceImpl extends BaseService<ApplicationPackageGit, ApplicationPackageGitDto> {

    private final ApplicationPackageGitRepository repository;
    private final ApplicationRepository applicationRepository;
    private final ApplicationPackageGitMapper mapper;

    public ApplicationPackageGitServiceImpl(ApplicationPackageGitRepository repository,
            ApplicationRepository applicationRepository, ApplicationPackageGitMapper mapper) {
        this.repository = repository;
        this.applicationRepository = applicationRepository;
        this.mapper = mapper;
    }

    @Override
    public ApplicationPackageGitDto save(ApplicationPackageGitDto dto) {
        ApplicationPackageGit entity = this.mapper.dtoToEntity(dto);

        // Check if the application exists
        Application application = this.applicationRepository.findById(dto.getApplication().getId())
                .orElseThrow(() -> new EntityNotFoundException("Application ID not found"));

        // Set the application on the entity
        entity.setApplication(application);

        return this.mapper.entityToDto(this.repository.save(entity));
    }

    @Override
    public ApplicationPackageGitDto update(ApplicationPackageGitDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }

    @Override
    public void deleteById(String id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteById'");
    }

    @Override
    public ApplicationPackageGitDto findById(UUID id) {
        return this.repository.findById(id)
                .map(entity -> this.mapper.entityToDto(entity))
                .orElseThrow(() -> new EntityNotFoundException("ID not found"));
    }

    public ApiResponsePaginated<ApplicationPackageGitDto> listApplicationPackages(ApiPageRequest request) {
        Pageable pageRequest = PageRequest.of(request.getPageNo(), request.getLimit());
        Page<ApplicationPackageGit> pageResult = this.repository.findAll(pageRequest);
        List<ApplicationPackageGitDto> dtoList = this.mapper.entityListToDtoList(pageResult.getContent());

        return new ApiResponsePaginated<>(pageResult, dtoList);
    }

}
