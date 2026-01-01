CREATE EXTENSION IF NOT EXISTS pg_trgm;


CREATE UNIQUE INDEX uq_employee_contract_open
    ON employment_contract (employee_id)
    WHERE end_date IS NULL;

CREATE INDEX idx_employee_profile_firstname_trgm
    ON employee_profile
    USING gin (firstname gin_trgm_ops);

CREATE INDEX idx_employee_profile_lastname_trgm
    ON employee_profile
    USING gin (lastname gin_trgm_ops);

CREATE INDEX idx_employee_profile_email_trgm
    ON employee_profile
    USING gin (email gin_trgm_ops);


CREATE INDEX idx_employee_contract_level_type_code_trgm
    ON contract_level_type
    USING gin (code gin_trgm_ops);

