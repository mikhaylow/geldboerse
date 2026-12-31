--liquibase formatted sql
--changeset andy:create_categories

CREATE TABLE categories (
    id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE
);

--rollback DROP TABLE categories