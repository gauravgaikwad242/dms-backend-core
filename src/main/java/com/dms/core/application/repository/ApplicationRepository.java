package com.dms.core.application.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dms.core.application.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, UUID> {
    boolean existsByApplicationCode(String applicationCode);
}
