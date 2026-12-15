CREATE TYPE verification_status AS ENUM(
       'VERIFIED','UNVERIFIED'
);
CREATE TABLE users(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    email VARCHAR(250) NOT NULL,
    password VARCHAR(250) NOT NULL,
    email_verification_status verification_status NOT NULL DEFAULT 'UNVERIFIED',
    created_at TIMESTAMP(6) DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT uk_user_email UNIQUE (email)

);