package com.dms.core.application.mapper;

import org.modelmapper.ModelMapper;
import org.modelmapper.PropertyMap;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.entity.Application;
import com.dms.core.common.mapper.AbstractMapper;

@Component
public class ApplicationMapper extends AbstractMapper<Application, ApplicationDto> {

    public ApplicationMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper) {
        super(modelMapper, configuredModelMapper, Application.class, ApplicationDto.class);
    }

    @Override
    public void configure() {
        PropertyMap<Application, ApplicationDto> map = new PropertyMap<Application, ApplicationDto>() {
            @Override
            protected void configure() {
                skip(destination.getApplicationPackage()); // skip mapping the full object
            }
        };
        this.configuredModelMapper.addMappings(map);
    }

    @Override
    public ApplicationDto entityToDtoPartial(Application entity) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'entityToDtoPartial'");
    }

    @Override
    public Application dtoToEntityPartial(ApplicationDto dto) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'dtoToEntityPartial'");
    }

}
