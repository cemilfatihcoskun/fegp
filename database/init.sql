-- dev
CREATE USER fegp_user WITH PASSWORD 'fegp_pass';
CREATE DATABASE fegp_db OWNER fegp_user ENCODING 'UTF8';
\c fegp_db
GRANT ALL ON SCHEMA public TO fegp_user;

-- test
CREATE USER fegp_test_user WITH PASSWORD 'fegp_test_pass';
CREATE DATABASE fegp_test_db OWNER fegp_test_user ENCODING 'UTF8';
\c fegp_test_db
GRANT ALL ON SCHEMA public TO fegp_test_user;