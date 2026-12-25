CREATE TABLE branch (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,
    branch_code VARCHAR(50) NOT NULL,
    name VARCHAR(150) NOT NULL,

    description VARCHAR(500),
    email VARCHAR(150),
    phone VARCHAR(30),
    address VARCHAR(255),
    country VARCHAR(100),

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_branch_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT uq_branch_company_code
        UNIQUE (company_id, branch_code),

    CONSTRAINT uq_branch_company_id
        UNIQUE (company_id, id),

    CONSTRAINT chk_branch_status
        CHECK (status IN ('ACTIVE', 'INACTIVE'))
);

CREATE INDEX idx_branch_company_id
    ON branch(company_id);