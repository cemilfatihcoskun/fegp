-- 1. Drop databases first so active/schema locks on them are gone
DROP DATABASE IF EXISTS fegp_db WITH (FORCE);
DROP DATABASE IF EXISTS fegp_test_db WITH (FORCE);

-- 2. Revoke schema privileges and drop/reassign objects owned by fegp_user
-- (Run in current DB; repeat inside fegp_db / fegp_test_db if needed before dropping them)
REVOKE ALL ON SCHEMA public FROM fegp_user;
REVOKE ALL ON ALL TABLES IN SCHEMA public FROM fegp_user;
REVOKE ALL ON ALL SEQUENCES IN SCHEMA public FROM fegp_user;
REVOKE ALL ON ALL FUNCTIONS IN SCHEMA public FROM fegp_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public REVOKE ALL ON TABLES FROM fegp_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public REVOKE ALL ON SEQUENCES FROM fegp_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public REVOKE ALL ON FUNCTIONS FROM fegp_user;

-- If fegp_user owns any database-level objects (like a schema or tables in postgres):
DROP OWNED BY fegp_user;

DROP USER IF EXISTS fegp_user;
DROP USER IF EXISTS fegp_test_user;
