package com.dms.core.application.entity.application_package;

import com.dms.core.application.entity.Application;
import com.dms.core.application.entity.BaseEntity;
import com.dms.core.application.enums.ApplicationCriticality;
import com.dms.core.application.enums.ApplicationStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "application_package")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "application_type")
@Getter
@Setter
public class ApplicationPackage extends BaseEntity {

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

    @ManyToOne(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
    @JoinColumn(name = "application", nullable = false)
    private Application application;
}
