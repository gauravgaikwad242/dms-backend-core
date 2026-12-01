package com.dms.core.application.service;

import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.entity.Application;
import com.dms.core.application.mapper.ApplicationMapper;
import com.dms.core.application.repository.ApplicationRepository;
import com.dms.core.common.exception.EntityAlreadyExistException;
import com.dms.core.common.exception.EntityNotFoundException;
import com.dms.core.common.model.api.request.ApiPageRequest;

@Service 
public class ApplicationServiceImpl extends BaseService<Application, ApplicationDto> {
    private final ApplicationRepository applicationRepository;
    private final ApplicationMapper applicationMapper;

    public ApplicationServiceImpl(ApplicationRepository applicationRepository, ApplicationMapper applicationMapper) {
        this.applicationRepository = applicationRepository;
        this.applicationMapper = applicationMapper;
    }

    @Override
    public ApplicationDto save(ApplicationDto dto) {
        Application application = this.applicationMapper.dtoToEntity(dto);
        return this.applicationMapper.entityToDto(this.applicationRepository.save(application));
    }

    @Override
    public ApplicationDto update(ApplicationDto dto) {
        // Implement update logic here
        return null;
    }

    @Override
    public void deleteById(String id) {
        // Implement delete logic here
    }

    @Override
    public ApplicationDto findById(UUID id) {
       
        return this.applicationRepository.findById(id)
        .map(dto -> this.applicationMapper.entityToDto(dto))
        .orElseThrow(()-> new EntityNotFoundException("ID not found"));
    }

    public Boolean doesApplicationCodeExist(String applicationCode) {
        return this.applicationRepository.existsByApplicationCode(applicationCode);
    }

    public ApplicationDto createApplication(ApplicationDto dto) {
        dto.setApplicationCode(dto.getApplicationCode().trim().toUpperCase());

        if (doesApplicationCodeExist(dto.getApplicationCode())) {
            throw new EntityAlreadyExistException("Application with code already exists.");
        }


        return this.save(dto);
    }

    public void listApplications(ApiPageRequest request) {
        Pageable pageRequest = PageRequest.of(request.getPageNo(), request.getLimit());
        Page<Application> page = this.applicationRepository.findAll(pageRequest);
      // implement pageresponse model class
    }
    
}
