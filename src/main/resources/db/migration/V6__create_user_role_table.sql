CREATE TABLE user_role (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,
    user_id UUID NOT NULL,
    role_id UUID NOT NULL,

    assigned_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_user_role_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT fk_user_role_user
        FOREIGN KEY (company_id, user_id)
        REFERENCES app_user(company_id, id),

    CONSTRAINT fk_user_role_role
        FOREIGN KEY (company_id, role_id)
        REFERENCES app_role(company_id, id),

    CONSTRAINT uq_user_role
        UNIQUE (company_id, user_id, role_id)
);

CREATE INDEX idx_user_role_company
    ON user_role(company_id);