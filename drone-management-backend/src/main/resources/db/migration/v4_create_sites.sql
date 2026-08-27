CREATE TABLE sites (
    id UUID PRIMARY KEY,

    name VARCHAR(255) NOT NULL,

    description VARCHAR(500),

    latitude DOUBLE PRECISION NOT NULL,

    longitude DOUBLE PRECISION NOT NULL,

    organisation_id UUID NOT NULL,

    created_at TIMESTAMP NOT NULL,

    updated_at TIMESTAMP NOT NULL,

    CONSTRAINT fk_sites_organisation
        FOREIGN KEY (organisation_id)
        REFERENCES organisations(id),

    CONSTRAINT uk_sites_name_organisation
        UNIQUE (name, organisation_id)
);

CREATE INDEX idx_sites_organisation_id
    ON sites(organisation_id);