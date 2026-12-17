CREATE TABLE otp_verification(
    id UUID PRIMARY KEY DEFAULT gen_random_uuid(),
    user_id UUID NOT NULL,
    otp_hash TEXT NOT NULL,
    attempts INTEGER NOT NULL DEFAULT 0,
    created_at TIMESTAMP(6) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    verified_at TIMESTAMP(6)  ,
    expires_at TIMESTAMP(6) NOT NULL,

    CONSTRAINT fk_otp_verification_user_id FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
)