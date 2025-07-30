-- Create databases and users for AMT services
-- This script runs when PostgreSQL container starts
-- For local development, we grant SUPERUSER privileges to allow creation of publications

-- Create Unleash database and user
CREATE USER unleash_user WITH PASSWORD 'unleash_password' SUPERUSER;
CREATE DATABASE unleash_db OWNER unleash_user;
GRANT ALL PRIVILEGES ON DATABASE unleash_db TO unleash_user;

-- Create amt-deltaker database and user with superuser privileges
CREATE USER amt_deltaker_user WITH PASSWORD 'amt_deltaker_password' SUPERUSER;
CREATE DATABASE amt_deltaker_db OWNER amt_deltaker_user;
GRANT ALL PRIVILEGES ON DATABASE amt_deltaker_db TO amt_deltaker_user;

-- Future services can be added here as needed
-- Example for amt-person-service:
-- CREATE USER amt_person_service_user WITH PASSWORD 'amt_person_service_password' SUPERUSER;
-- CREATE DATABASE amt_person_service_db OWNER amt_person_service_user;
-- GRANT ALL PRIVILEGES ON DATABASE amt_person_service_db TO amt_person_service_user;

-- Example for amt-arrangor:
-- CREATE USER amt_arrangor_user WITH PASSWORD 'amt_arrangor_password' SUPERUSER;
-- CREATE DATABASE amt_arrangor_db OWNER amt_arrangor_user;
-- GRANT ALL PRIVILEGES ON DATABASE amt_arrangor_db TO amt_arrangor_user;