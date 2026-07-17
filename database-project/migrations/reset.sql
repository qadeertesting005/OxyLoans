-- ============================================================
-- Drops all Customer Master tables. Use to reset a local/dev database.
-- Run migrations/V1__create_customer_schema.sql again afterwards.
-- ============================================================

DROP TABLE IF EXISTS income_expense_details CASCADE;
DROP TABLE IF EXISTS employment_details CASCADE;
DROP TABLE IF EXISTS communication_details CASCADE;
DROP TABLE IF EXISTS personal_details CASCADE;
DROP TABLE IF EXISTS customers CASCADE;
