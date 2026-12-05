package com.dms.core.application.mapper.application_package;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.dms.core.application.dto.application_package.ApplicationPackageDto;
import com.dms.core.application.entity.application_package.ApplicationPackage;
import com.dms.core.common.mapper.AbstractMapper;

@Component 
public class ApplicationPackageMapper extends AbstractMapper<ApplicationPackage, ApplicationPackageDto> {

    public ApplicationPackageMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        super(modelMapper, configuredModelMapper, ApplicationPackage.class, ApplicationPackageDto.class);
    }

    @Override
    public void configure() {
        PropertyMap<ApplicationPackage, ApplicationPackageDto> map = new PropertyMap<ApplicationPackage, ApplicationPackageDto>() {
            @Override
            protected void configure() {
                skip(destination.getApplication()); // skip mapping the full object
            }
        };
        this.configuredModelMapper.addMappings(map);
    }

    @Override
    public ApplicationPackageDto entityToDtoPartial(ApplicationPackage entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityToDtoPartial'");
    }

    @Override
    public ApplicationPackage dtoToEntityPartial(ApplicationPackageDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntityPartial'");
    }
}
