CREATE TABLE app_role (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,

    name VARCHAR(100) NOT NULL,
    code VARCHAR(100) NOT NULL,
    description VARCHAR(500),

    is_system_role BOOLEAN NOT NULL DEFAULT FALSE,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_role_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT uq_role_company_id
        UNIQUE (company_id, id),

    CONSTRAINT uq_role_company_code
        UNIQUE (company_id, code),

    CONSTRAINT uq_role_company_name
        UNIQUE (company_id, name)
);

CREATE INDEX idx_role_company_id
    ON app_role(company_id);