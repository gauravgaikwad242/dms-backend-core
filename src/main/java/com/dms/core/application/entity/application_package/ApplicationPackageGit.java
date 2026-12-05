package com.dms.core.application.entity.application_package;

import com.dms.core.application.enums.GitProvider;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "application_package_git")
@DiscriminatorValue("GIT")
@Getter
@Setter
public class ApplicationPackageGit extends ApplicationPackage {

    @Column(name = "repository_url", nullable = false)
    private String repositoryUrl;

    @Column(name = "branch", nullable = false)
    private String branch;

    @Column(name = "provider", nullable = false)
    @Enumerated(EnumType.STRING)
    private GitProvider provider;

    @Column(name = "username", nullable = false)
    private String username;

    @Column(name = "credential_reference")
    private String credentialReference;

}
