create table
    application (
        id UUID PRIMARY KEY,
        application_code VARCHAR(50) NOT NULL UNIQUE,
        name VARCHAR(50) NOT NULL,
        description TEXT,
        criticality VARCHAR(50) NOT NULL,
        status VARCHAR(50) NOT NULL,
        created_at TIMESTAMPTZ NOT NULL,
        updated_at TIMESTAMPTZ,
        CONSTRAINT chk_application_criticality CHECK (criticality IN ('LOW', 'MEDIUM', 'HIGH')),
        CONSTRAINT chk_application_status CHECK (
            status IN ('PRE_ACTIVE', 'ACTIVE', 'INACTIVE', 'RETIRED')
        )
    )