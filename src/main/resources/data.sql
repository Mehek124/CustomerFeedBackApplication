-- Seed default admin user (password: admin123, role: ADMIN)
-- This runs on every startup because the DB is in-memory (create-drop)
INSERT INTO users (username, email, password, role)
VALUES ('admin', 'admin@example.com', 'admin123', 'ADMIN');
