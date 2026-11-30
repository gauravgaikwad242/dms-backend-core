package com.dms.core.application.service;

import org.springframework.stereotype.Service;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.entity.Application;
import com.dms.core.application.mapper.ApplicationMapper;
import com.dms.core.application.repository.ApplicationRepository;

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
    public ApplicationDto findById(String id) {
        // Implement find logic here
        return null;
    }
    
}
