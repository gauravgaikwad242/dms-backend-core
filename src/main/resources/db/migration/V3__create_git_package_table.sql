CREATE TABLE
    application_package_git (
        id UUID PRIMARY KEY,

        application_package UUID,
        provider VARCHAR(50) NOT NULL,
        username VARCHAR(50) NOT NULL,
        credential_reference VARCHAR(255),
        repository_url VARCHAR(1000) NOT NULL,
        branch VARCHAR(255) NOT NULL,
        CONSTRAINT fk_git_package_application_package FOREIGN KEY (application_package) REFERENCES application_package (id),
        CONSTRAINT chk_git_package_provider CHECK (
            provider IN ('GITHUB', 'GITLAB', 'BITBUCKET', 'OTHER')
        )
    )