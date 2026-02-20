CREATE TABLE posts
(
    post_id    SERIAL PRIMARY KEY,
    title      VARCHAR(128) NOT NULL,
    content    TEXT         NOT NULL,
    tags       text[]    DEFAULT ARRAY []::text[],
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    author_id  BIGINT       NOT NULL
);