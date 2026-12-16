-- ChatAnonim - role i uprawnienia
-- Skrypt wykonywany jako administrator postgres
-- Haslo uzytkownika ustawiamy oddzielnie

CREATE ROLE chatanonim_app
    WITH LOGIN
    NOSUPERUSER
    NOCREATEDB
    NOCREATEROLE
    NOREPLICATION
    NOBYPASSRLS;

GRANT CONNECT ON DATABASE chatanonim
TO chatanonim_app;

GRANT USAGE ON SCHEMA core, registration, session
TO chatanonim_app;

GRANT SELECT, INSERT, UPDATE, DELETE
      ON ALL TABLES IN SCHEMA core, registration, session
          TO chatanonim_app;
