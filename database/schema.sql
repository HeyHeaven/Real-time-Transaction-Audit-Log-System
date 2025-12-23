-- Create Database
CREATE DATABASE transaction_system;

-- Connect to the database
\c transaction_system;

-- ===================================================================
-- USERS TABLE
-- ===================================================================
CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    balance DECIMAL(15, 2) NOT NULL DEFAULT 0.00,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    version BIGINT DEFAULT 0,  -- For optimistic locking
    CONSTRAINT chk_balance CHECK (balance >= 0)
);

-- Indexes for users table
CREATE INDEX idx_users_username ON users(username);
CREATE INDEX idx_users_email ON users(email);

-- ===================================================================
-- TRANSACTIONS TABLE
-- ===================================================================
CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) NOT NULL,
    CONSTRAINT fk_sender FOREIGN KEY (sender_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_receiver FOREIGN KEY (receiver_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT chk_amount CHECK (amount > 0),
    CONSTRAINT chk_different_users CHECK (sender_id != receiver_id)
);

-- Indexes for transactions table
CREATE INDEX idx_transactions_sender ON transactions(sender_id);
CREATE INDEX idx_transactions_receiver ON transactions(receiver_id);
CREATE INDEX idx_transactions_timestamp ON transactions(timestamp DESC);
CREATE INDEX idx_transactions_status ON transactions(status);

-- ===================================================================
-- AUDIT_LOGS TABLE (Immutable)
-- ===================================================================
CREATE TABLE audit_logs (
    id BIGSERIAL PRIMARY KEY,
    transaction_id BIGINT NOT NULL,
    sender_id BIGINT NOT NULL,
    receiver_id BIGINT NOT NULL,
    amount DECIMAL(15, 2) NOT NULL,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    status VARCHAR(20) NOT NULL,
    sender_balance_before DECIMAL(15, 2),
    sender_balance_after DECIMAL(15, 2),
    receiver_balance_before DECIMAL(15, 2),
    receiver_balance_after DECIMAL(15, 2),
    CONSTRAINT fk_audit_transaction FOREIGN KEY (transaction_id) REFERENCES transactions(id) ON DELETE CASCADE
);

-- Indexes for audit_logs table
CREATE INDEX idx_audit_transaction ON audit_logs(transaction_id);
CREATE INDEX idx_audit_timestamp ON audit_logs(timestamp DESC);
CREATE INDEX idx_audit_sender ON audit_logs(sender_id);
CREATE INDEX idx_audit_receiver ON audit_logs(receiver_id);

-- ===================================================================
-- SAMPLE DATA FOR TESTING
-- ===================================================================

-- Insert test users (password: "password" hashed with BCrypt strength 10)
INSERT INTO users (username, email, password, balance) VALUES
('alice', 'alice@example.com', '$2a$10$rJGkJZXqKx7Y0N8kN5Y.PeXQVH3hVNqYxK8N5Y.PeXQVH3hVNqYxK', 1000.00),
('bob', 'bob@example.com', '$2a$10$rJGkJZXqKx7Y0N8kN5Y.PeXQVH3hVNqYxK8N5Y.PeXQVH3hVNqYxK', 1500.00),
('charlie', 'charlie@example.com', '$2a$10$rJGkJZXqKx7Y0N8kN5Y.PeXQVH3hVNqYxK8N5Y.PeXQVH3hVNqYxK', 2000.00),
('diana', 'diana@example.com', '$2a$10$rJGkJZXqKx7Y0N8kN5Y.PeXQVH3hVNqYxK8N5Y.PeXQVH3hVNqYxK', 2500.00);

-- Note: The hashed password above is a placeholder.
-- Actual passwords will be hashed by the application during registration.
-- Default password for manual testing: "password"

-- ===================================================================
-- VIEWS (Optional - for reporting)
-- ===================================================================

-- View for user transaction summary
CREATE VIEW user_transaction_summary AS
SELECT
    u.id AS user_id,
    u.username,
    u.balance,
    COUNT(DISTINCT t1.id) AS total_sent,
    COUNT(DISTINCT t2.id) AS total_received,
    COALESCE(SUM(DISTINCT t1.amount), 0) AS total_sent_amount,
    COALESCE(SUM(DISTINCT t2.amount), 0) AS total_received_amount
FROM users u
LEFT JOIN transactions t1 ON u.id = t1.sender_id
LEFT JOIN transactions t2 ON u.id = t2.receiver_id
GROUP BY u.id, u.username, u.balance;

-- ===================================================================
-- FUNCTIONS (Optional - for advanced features)
-- ===================================================================

-- Function to get user's total transaction count
CREATE OR REPLACE FUNCTION get_user_transaction_count(user_id_param BIGINT)
RETURNS INTEGER AS $$
DECLARE
    transaction_count INTEGER;
BEGIN
    SELECT COUNT(*) INTO transaction_count
    FROM transactions
    WHERE sender_id = user_id_param OR receiver_id = user_id_param;

    RETURN transaction_count;
END;
$$ LANGUAGE plpgsql;

-- ===================================================================
-- TRIGGERS (Optional - for audit trail verification)
-- ===================================================================

-- Prevent updates or deletes on audit_logs (immutability)
CREATE OR REPLACE FUNCTION prevent_audit_modification()
RETURNS TRIGGER AS $$
BEGIN
    RAISE EXCEPTION 'Audit logs are immutable and cannot be modified or deleted';
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_prevent_audit_update
BEFORE UPDATE ON audit_logs
FOR EACH ROW
EXECUTE FUNCTION prevent_audit_modification();

CREATE TRIGGER trg_prevent_audit_delete
BEFORE DELETE ON audit_logs
FOR EACH ROW
EXECUTE FUNCTION prevent_audit_modification();

-- ===================================================================
-- GRANTS (Optional - for multi-user environments)
-- ===================================================================

-- Grant appropriate permissions
-- GRANT SELECT, INSERT ON users TO transaction_app_user;
-- GRANT SELECT, INSERT ON transactions TO transaction_app_user;
-- GRANT SELECT, INSERT ON audit_logs TO transaction_app_user;
-- GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO transaction_app_user;

-- ===================================================================
-- USEFUL QUERIES FOR MONITORING
-- ===================================================================

-- Check database connection
-- SELECT NOW();

-- View all users with balances
-- SELECT id, username, email, balance, created_at FROM users ORDER BY id;

-- View recent transactions
-- SELECT t.id, s.username AS sender, r.username AS receiver, t.amount, t.timestamp, t.status
-- FROM transactions t
-- JOIN users s ON t.sender_id = s.id
-- JOIN users r ON t.receiver_id = r.id
-- ORDER BY t.timestamp DESC
-- LIMIT 20;

-- View audit logs
-- SELECT * FROM audit_logs ORDER BY timestamp DESC LIMIT 20;

-- Check for orphaned audit logs (should be empty)
-- SELECT al.* FROM audit_logs al
-- LEFT JOIN transactions t ON al.transaction_id = t.id
-- WHERE t.id IS NULL;
