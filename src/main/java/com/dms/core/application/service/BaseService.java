package com.dms.core.application.service;

import java.util.UUID;

public abstract class BaseService<E, DTO> {
    public abstract DTO save(DTO dto);

    public abstract DTO update(DTO dto);

    public abstract void deleteById(String id);

    public abstract DTO findById(UUID id);
}
