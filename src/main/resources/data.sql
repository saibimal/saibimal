-- Sample seed data loaded automatically on startup (H2 profile only)
INSERT INTO users (name, email, password, role, created_at, updated_at)
VALUES
  ('Alice Admin',  'alice@example.com', 'hashed_password_1', 'ADMIN', NOW(), NOW()),
  ('Bob User',     'bob@example.com',   'hashed_password_2', 'USER',  NOW(), NOW()),
  ('Carol User',   'carol@example.com', 'hashed_password_3', 'USER',  NOW(), NOW());
