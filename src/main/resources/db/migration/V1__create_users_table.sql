CREATE TABLE users(
    id UUID PRIMARY KEY ,
full_name VARCHAR(100) NOT NULL ,
email VARCHAR(255) NOT NULL ,
password_hash VARCHAR(255) NOT NULL ,
role VARCHAR(20) NOT NULL DEFAULT 'USER' ,
account_status VARCHAR(30) NOT NULL DEFAULT 'PENDING_VERIFICATION',
email_verified BOOLEAN NOT NULL DEFAULT FALSE,
created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
CONSTRAINT chk_user_role CHECK (role IN ('USER','ADMIN') ),
CONSTRAINT chk_user_status CHECK (account_status IN (
    'PENDING_VERIFICATION',
    'ACTIVE',
    'SUSPENDED',
    'PENDING_ACTIVATION'
    )  )
);

CREATE UNIQUE INDEX
idx_users_email_lower
ON users (LOWER(email));

CREATE INDEX idx_users_account_status ON users (account_status);

CREATE INDEX idx_users_role ON users (role);