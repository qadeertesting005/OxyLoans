CREATE TABLE IF NOT EXISTS loan_applications (
    loan_application_id BIGSERIAL PRIMARY KEY,
    customer_id BIGINT NOT NULL REFERENCES customers(customer_id),
    loan_product_code VARCHAR(40) NOT NULL,
    loan_product_name VARCHAR(100) NOT NULL,
    loan_amount_requested NUMERIC(15,2) NOT NULL CHECK (loan_amount_requested > 0),
    project_cost NUMERIC(15,2) NOT NULL CHECK (project_cost >= loan_amount_requested),
    interest_type VARCHAR(20) NOT NULL,
    interest_rate NUMERIC(5,2) NOT NULL CHECK (interest_rate > 0 AND interest_rate <= 100),
    initial_holiday_period_months INTEGER NOT NULL CHECK (initial_holiday_period_months >= 0),
    loan_period_months INTEGER NOT NULL CHECK (loan_period_months > initial_holiday_period_months),
    installment_periodicity VARCHAR(20) NOT NULL,
    margin_required_percent NUMERIC(5,2) NOT NULL CHECK (margin_required_percent BETWEEN 0 AND 100),
    margin_offered_percent NUMERIC(5,2) NOT NULL CHECK (margin_offered_percent BETWEEN 0 AND 100),
    loan_purpose VARCHAR(100) NOT NULL,
    loan_description VARCHAR(1000) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_by VARCHAR(100) NOT NULL, created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_by VARCHAR(100), updated_at TIMESTAMP NOT NULL DEFAULT now(),
    CONSTRAINT uk_loan_application_customer_product_active UNIQUE (customer_id, loan_product_code, status)
);
CREATE INDEX IF NOT EXISTS idx_loan_applications_customer ON loan_applications(customer_id);
