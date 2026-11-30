package com.dms.core.application.service;

public abstract class BaseService<E, DTO> {
    public abstract DTO save(DTO dto);
    public abstract DTO update(DTO dto);
    public abstract void deleteById(String id);
    public abstract DTO findById(String id);
}
