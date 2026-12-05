package com.dms.core.application.entity;

import java.util.List;

import com.dms.core.application.entity.application_package.ApplicationPackage;
import com.dms.core.application.enums.ApplicationCriticality;
import com.dms.core.application.enums.ApplicationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Table(name = "application")
@Entity
@Getter
@Setter
public class Application extends BaseEntity {

    @Column(name = "application_code", updatable = false, nullable = false)
    private String applicationCode;

    @Column(name = "name", updatable = true, nullable = false)
    private String name;

    @Column(name = "description")
    private String description;

    @Column(name = "criticality", nullable = false)
    @Enumerated(EnumType.STRING)
    private ApplicationCriticality criticality;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private ApplicationStatus status;

    @OneToMany(mappedBy = "application", fetch = FetchType.LAZY)
    private List<ApplicationPackage> applicationPackages;

    public Application() {
    }

}
