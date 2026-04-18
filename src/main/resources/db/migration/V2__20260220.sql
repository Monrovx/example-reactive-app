CREATE TABLE posts
(
    post_id    UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    title      VARCHAR(128) NOT NULL,
    content    TEXT         NOT NULL,
    tags       text[]    DEFAULT ARRAY []::text[],
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    author_id  BIGINT       NOT NULL
);