-- ============================================================
-- Loan Origination System (LOS)
-- Module: Add Co-Applicant / Co-obligant / Guarantor
-- Database: PostgreSQL
-- ============================================================

CREATE TYPE applicant_type AS ENUM ('CO_APPLICANT', 'CO_OBLIGANT', 'GUARANTOR');
CREATE TYPE gender_type AS ENUM ('MALE', 'FEMALE', 'OTHER');
CREATE TYPE marital_status_type AS ENUM ('SINGLE', 'MARRIED', 'DIVORCED', 'WIDOWED');
CREATE TYPE employment_type AS ENUM ('SALARIED', 'SELF_EMPLOYED', 'BUSINESS', 'PROFESSIONAL', 'UNEMPLOYED', 'RETIRED');

-- Minimal reference to the primary loan customer / proposal that
-- co-applicants get linked to. In a full system these already exist;
-- kept slim here since they are out of scope for this use case.
CREATE TABLE loan_customer (
    customer_id      BIGSERIAL PRIMARY KEY,
    first_name       VARCHAR(100) NOT NULL,
    last_name        VARCHAR(100) NOT NULL,
    loan_product     VARCHAR(100),
    created_at       TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE co_applicant (
    id                      BIGSERIAL PRIMARY KEY,
    customer_id             BIGINT NOT NULL REFERENCES loan_customer(customer_id) ON DELETE CASCADE,
    applicant_type          applicant_type NOT NULL,
    generated_customer_id   VARCHAR(30) UNIQUE,           -- Customer ID created for this co-applicant

    -- Personal Details
    first_name              VARCHAR(100) NOT NULL,
    middle_name              VARCHAR(100),
    last_name                VARCHAR(100) NOT NULL,
    father_name               VARCHAR(150),
    date_of_birth              DATE NOT NULL,
    age                        INTEGER,
    gender                     gender_type,
    marital_status              marital_status_type,
    nominee_name                 VARCHAR(150),
    nominee_relation              VARCHAR(50),

    -- Communication Details
    phone_number                VARCHAR(15),
    mobile_number                 VARCHAR(15) NOT NULL,
    email_id                       VARCHAR(150),
    residence_address                TEXT,
    office_address                   TEXT,
    permanent_address                TEXT,
    district                           VARCHAR(100),
    state                               VARCHAR(100),

    -- Employment Details
    employment_type                   employment_type,
    company_name                       VARCHAR(150),
    designation                          VARCHAR(100),
    employment_office_address             TEXT,
    experience_years                       INTEGER,
    experience_months                      INTEGER,

    -- Income & Expenses Details
    monthly_income                          NUMERIC(15,2),
    monthly_expenses                        NUMERIC(15,2),
    emi_payment                             NUMERIC(15,2),

    status                                  VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at                              TIMESTAMP NOT NULL DEFAULT now(),
    updated_at                              TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX idx_co_applicant_customer_id ON co_applicant(customer_id);
CREATE INDEX idx_co_applicant_type ON co_applicant(applicant_type);

-- Sample loan customer so the frontend has something to link to out of the box
INSERT INTO loan_customer (first_name, last_name, loan_product)
VALUES ('Ravi', 'Kumar', 'Home Loan');
