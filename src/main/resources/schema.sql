CREATE TABLE IF NOT EXISTS todo
(
    id          SERIAL PRIMARY KEY UNIQUE NOT NULL,
    title       VARCHAR(255),
    description TEXT,
    is_done     BOOLEAN   DEFAULT FALSE,
    create_at   TIMESTAMP DEFAULT now(),
    delete_at   TIMESTAMP
);

