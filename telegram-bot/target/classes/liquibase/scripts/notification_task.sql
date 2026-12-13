-- liquibase formatted sql

-- changeset jenya:1
CREATE TABLE notification_task (
    id BIGSERIAL PRIMARY KEY,
    chat_id BIGINT NOT NULL,
    notification_text TEXT NOT NULL,
    notification_date TIMESTAMP NOT NULL
);
