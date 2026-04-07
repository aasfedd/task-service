DO $$
    BEGIN
        IF NOT EXISTS(SELECT FROM pg_catalog.pg_roles WHERE rolname = 'taskuser') THEN
            CREATE USER taskuser WITH
                PASSWORD 'task_password'
                LOGIN
                CONNECTION LIMIT 100;
        END IF;
    END $$;

CREATE DATABASE task
    OWNER = taskuser
    ENCODING = 'UTF8'
    LC_COLLATE = 'en_US.utf8'
    LC_CTYPE = 'en_US.utf8'
    TEMPLATE = template0;



\c task

CREATE SCHEMA IF NOT EXISTS task_service AUTHORIZATION taskuser;

GRANT ALL PRIVILEGES ON SCHEMA task_service TO taskuser;
GRANT USAGE ON SCHEMA task_service TO taskuser;

ALTER DEFAULT PRIVILEGES IN SCHEMA task_service
    GRANT ALL ON TABLES TO taskuser;

ALTER DEFAULT PRIVILEGES IN SCHEMA task_service
    GRANT ALL ON SEQUENCES TO taskuser;

ALTER DEFAULT PRIVILEGES IN SCHEMA task_service
    GRANT ALL ON FUNCTIONS TO taskuser;

ALTER ROLE taskuser SET search_path = task_service, public;
\echo 'Database initialization completed successfully!'