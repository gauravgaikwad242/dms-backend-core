package com.dms.core.application.mapper.application_package;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.dms.core.application.dto.application_package.ApplicationPackageGitDto;
import com.dms.core.application.entity.application_package.ApplicationPackageGit;
import com.dms.core.common.mapper.AbstractMapper;

@Component 
public class ApplicationPackageGitMapper extends AbstractMapper<ApplicationPackageGit, ApplicationPackageGitDto> {

    public ApplicationPackageGitMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        super(modelMapper, configuredModelMapper, ApplicationPackageGit.class, ApplicationPackageGitDto.class);
    }

    @Override
    public void configure() {
       
    }

    @Override
    public ApplicationPackageGitDto entityToDtoPartial(ApplicationPackageGit entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityToDtoPartial'");
    }

    @Override
    public ApplicationPackageGit dtoToEntityPartial(ApplicationPackageGitDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntityPartial'");
    }

}
