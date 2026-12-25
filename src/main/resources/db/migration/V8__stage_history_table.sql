CREATE TABLE stage_history (
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),

    company_id UUID NOT NULL,

    entity_type VARCHAR(100) NOT NULL,
    entity_id UUID NOT NULL,

    previous_stage VARCHAR(100),
    current_stage VARCHAR(100) NOT NULL,

    remarks TEXT,

    changed_by UUID,

    changed_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_stage_history_company
        FOREIGN KEY (company_id)
        REFERENCES organisation(id),

    CONSTRAINT fk_stage_history_user
        FOREIGN KEY (company_id, changed_by)
        REFERENCES app_user(company_id, id)
);

CREATE INDEX idx_stage_history_company
    ON stage_history(company_id);

CREATE INDEX idx_stage_history_entity
    ON stage_history(company_id, entity_type, entity_id);

CREATE INDEX idx_stage_history_changed_at
    ON stage_history(company_id, changed_at);