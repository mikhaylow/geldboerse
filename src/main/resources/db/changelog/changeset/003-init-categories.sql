--liquibase formatted sql
--changeset andy:init-categories

INSERT INTO categories (name) VALUES ('Transport'), ('Products'), ('Cafe');