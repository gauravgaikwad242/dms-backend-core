CREATE TABLE
    application_package (
        id UUID PRIMARY KEY,
        name VARCHAR(50) NOT NULL,
        description TEXT,
        criticality VARCHAR(50) NOT NULL,
        status VARCHAR(50) NOT NULL,
        application_type VARCHAR(50),
        created_at TIMESTAMPTZ NOT NULL,
        updated_at TIMESTAMPTZ,
        application UUID,
        CONSTRAINT fk_application_package_applications FOREIGN KEY (application) REFERENCES application (id),
        CONSTRAINT chk_application_criticality CHECK (criticality IN ('LOW', 'MEDIUM', 'HIGH')),
        CONSTRAINT chk_application_status CHECK (
            status IN ('PRE_ACTIVE', 'ACTIVE', 'INACTIVE', 'RETIRED')
        )
    );