CREATE TABLE organisations (
    id UUID PRIMARY KEY,

    name VARCHAR(255) NOT NULL,

    description VARCHAR(500),

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT uk_organisations_name
        UNIQUE (name)
);