-- ============================================================
-- Sample seed data for local development / demo purposes only.
-- Safe to run after V1__create_customer_schema.sql.
-- ============================================================

INSERT INTO customers (customer_code, status, created_by)
VALUES ('CUST-2026-000001', 'ACTIVE', 'BO-1042')
ON CONFLICT (customer_code) DO NOTHING;

INSERT INTO personal_details (
    customer_id, first_name, last_name, date_of_birth, gender, pan_no,
    marital_status, nationality, residential_status,
    educational_qualification, existing_borrower_status
)
SELECT customer_id, 'Asha', 'Rao', DATE '1990-04-12', 'Female', 'ABCPR1234F',
       'Married', 'Indian', 'Resident', 'Post Graduate', 'New'
FROM customers WHERE customer_code = 'CUST-2026-000001'
ON CONFLICT (customer_id) DO NOTHING;

INSERT INTO communication_details (
    customer_id, current_address_line1, current_city, current_state,
    current_pincode, current_residence_ownership, mobile_no, email_id
)
SELECT customer_id, '12 MG Road', 'Hyderabad', 'Telangana', '500001',
       'Owned', '9876543210', 'asha.rao@example.com'
FROM customers WHERE customer_code = 'CUST-2026-000001'
ON CONFLICT (customer_id) DO NOTHING;

INSERT INTO employment_details (
    customer_id, occupation, company_name, designation, years_in_current_company
)
SELECT customer_id, 'Salaried', 'Acme Technologies', 'Senior Analyst', 4.5
FROM customers WHERE customer_code = 'CUST-2026-000001'
ON CONFLICT (customer_id) DO NOTHING;

INSERT INTO income_expense_details (
    customer_id, monthly_income, other_income, monthly_expenses, savings, emi_payment, stability_of_income
)
SELECT customer_id, 75000, 5000, 30000, 200000, 8000, 'Stable'
FROM customers WHERE customer_code = 'CUST-2026-000001'
ON CONFLICT (customer_id) DO NOTHING;
