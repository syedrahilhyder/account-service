-- Sample accounts for testing
INSERT INTO accounts (user_id, account_number, account_type, balance, currency, active, created_at, updated_at) 
VALUES ('user123', 'ACC1001', 'SAVINGS', 15000.00, 'USD', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO accounts (user_id, account_number, account_type, balance, currency, active, created_at, updated_at) 
VALUES ('user123', 'ACC1002', 'CURRENT', 5000.00, 'USD', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO accounts (user_id, account_number, account_type, balance, currency, active, created_at, updated_at) 
VALUES ('user456', 'ACC2001', 'SAVINGS', 20000.00, 'USD', true, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
