package com.dms.core.application.repository.application_package;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dms.core.application.entity.application_package.ApplicationPackageGit;

public interface ApplicationPackageGitRepository extends JpaRepository<ApplicationPackageGit, UUID> {

}
