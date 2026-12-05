package com.dms.core.common.mapper;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Qualifier;

import com.dms.core.common.utility.UtilityFunction;

/**
 * Rules for mapping
 * -
 */
public abstract class AbstractMapper<E, Dto> {
    protected final ModelMapper modelMapper;
    protected final ModelMapper configuredModelMapper;
    private final Class<Dto> dtoClass;
    private final Class<E> entityClass;

    public AbstractMapper(ModelMapper modelMapper,
            @Qualifier("configuredModelMapper") ModelMapper configuredModelMapper,
            Class<E> entityClass, Class<Dto> dtoClass) {
        this.modelMapper = modelMapper;
        this.configuredModelMapper = configuredModelMapper;
        this.dtoClass = dtoClass;
        this.entityClass = entityClass;
        this.configure();
    }

    public abstract void configure();

    public Dto entityToDto(E entity) {
        return this.configuredModelMapper.map(entity, this.dtoClass);
    }

    public E dtoToEntity(Dto dto) {
        return this.configuredModelMapper.map(dto, this.entityClass);
    }

    public abstract Dto entityToDtoPartial(E entity);

    public abstract E dtoToEntityPartial(Dto dto);

    public List<Dto> entityListToDtoList(List<E> entityList) {
        return UtilityFunction.getStream(entityList).map(this::entityToDto).collect(Collectors.toList());
    }

    public List<E> dtoListToEntityList(List<Dto> dtoList) {
        return UtilityFunction.getStream(dtoList).map(this::dtoToEntity).collect(Collectors.toList());
    }

}
