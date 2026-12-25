CREATE TABLE role_claim (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,
    role_id UUID NOT NULL,
    claim_id UUID NOT NULL,

    assigned_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_role_claim_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT fk_role_claim_role
        FOREIGN KEY (company_id, role_id)
        REFERENCES app_role(company_id, id),

    CONSTRAINT fk_role_claim_claim
        FOREIGN KEY (company_id, claim_id)
        REFERENCES app_claim(company_id, id),

    CONSTRAINT uq_role_claim
        UNIQUE (company_id, role_id, claim_id)
);

CREATE INDEX idx_role_claim_company
    ON role_claim(company_id);