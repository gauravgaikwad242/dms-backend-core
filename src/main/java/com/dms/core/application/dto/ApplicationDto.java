package com.dms.core.application.dto;

import com.dms.core.application.enums.ApplicationCriticality;
import com.dms.core.application.enums.ApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@EqualsAndHashCode (onlyExplicitlyIncluded = true)
@NoArgsConstructor 
@AllArgsConstructor 
public class ApplicationDto {

    private String applicationCode;
    private String name;
    private String description;
    private ApplicationCriticality criticality;
    private ApplicationStatus status;
    
}
