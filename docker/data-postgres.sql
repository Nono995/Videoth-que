-- Contents of schema.sql adapted for Postgres
CREATE SCHEMA videotheque_schema AUTHORIZATION postgres;

CREATE TABLE videotheque_schema.actor (
    id SERIAL PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    bio VARCHAR(255)
);

-- similar for other tables...

