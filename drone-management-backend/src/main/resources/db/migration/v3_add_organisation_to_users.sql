ALTER TABLE users
ADD COLUMN organisation_id UUID;

ALTER TABLE users
ADD CONSTRAINT fk_users_organisation
FOREIGN KEY (organisation_id)
REFERENCES organisations(id);