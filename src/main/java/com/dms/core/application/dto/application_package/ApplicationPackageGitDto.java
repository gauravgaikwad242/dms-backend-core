package com.dms.core.application.dto.application_package;

import com.dms.core.application.enums.GitProvider;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationPackageGitDto extends ApplicationPackageDto {

    @NotBlank(message = "Repository URL cannot be blank")
    private String repositoryUrl;

    @NotBlank(message = "Branch cannot be blank")
    private String branch;

    @NotNull (message = "Provider cannot be blank")
    private GitProvider provider;

    @NotBlank(message = "Username cannot be blank")
    private String username;

    private String credentialReference;

}
