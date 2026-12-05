package com.dms.core.application.dto.application_package;

import com.dms.core.application.dto.ApplicationDto;
import com.dms.core.application.dto.BaseEntityDto;
import com.dms.core.application.enums.ApplicationCriticality;
import com.dms.core.application.enums.ApplicationStatus;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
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
public class ApplicationPackageDto extends BaseEntityDto {

    @NotBlank(message = "Application Package Name is required")

    @Size(min = 1, max = 50, message = "Application Name can be from 1 to 50 character length")
    @NotBlank(message = "Application Name is required")
    private String name;

    @Size(min = 1, max = 500, message = "Application Name can be from 1 to 50 character length")
    private String description;

    @NotNull(message = "Application Criticality is required")
    private ApplicationCriticality criticality;

    @NotNull(message = "Application Status is required")
    private ApplicationStatus status;

    @NotNull(message = "Application is required")
    private ApplicationDto application;

}
