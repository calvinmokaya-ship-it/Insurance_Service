CREATE TABLE app_claim (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,

    name VARCHAR(100) NOT NULL,
    code VARCHAR(150) NOT NULL,
    description VARCHAR(500),

    resource VARCHAR(100),
    action VARCHAR(50),

    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_claim_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT uq_claim_company_id
        UNIQUE (company_id, id),

    CONSTRAINT uq_claim_company_code
        UNIQUE (company_id, code)
);

CREATE INDEX idx_claim_company_id
    ON app_claim(company_id);