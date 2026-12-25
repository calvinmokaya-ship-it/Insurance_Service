CREATE TABLE app_user (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,
    branch_id UUID,

    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,

    email VARCHAR(150) NOT NULL,
    username VARCHAR(100) NOT NULL,
    password_hash VARCHAR(255) NOT NULL,

    phone VARCHAR(30),

    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    last_login_at TIMESTAMP WITH TIME ZONE,

    created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT fk_user_branch
        FOREIGN KEY (company_id, branch_id)
        REFERENCES branch(company_id, id),

    CONSTRAINT uq_user_company_id
        UNIQUE (company_id, id),

    CONSTRAINT uq_user_company_email
        UNIQUE (company_id, email),

    CONSTRAINT uq_user_company_username
        UNIQUE (company_id, username),

    CONSTRAINT chk_user_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'LOCKED', 'PENDING'))
);

CREATE INDEX idx_user_company_id
    ON app_user(company_id);

CREATE INDEX idx_user_branch_id
    ON app_user(company_id, branch_id);