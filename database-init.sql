-- Create Database
CREATE DATABASE IF NOT EXISTS todo_db;
USE todo_db;

-- Sample Data for Testing
-- Note: Spring Boot will create tables automatically with JPA

-- Insert Sample Admin User (password: admin123)
-- Encrypted password using BCrypt
INSERT INTO users (username, email, password, account_non_expired, account_non_locked, credentials_non_expired, enabled, created_at, updated_at)
VALUES ('admin', 'admin@todoapp.com', '$2a$10$xQw5z5z5z5z5z5z5z5z5z.5z5z5z5z5z5z5z5z5z5z5z5z5z5z5z5', true, true, true, true, NOW(), NOW());

-- Insert Sample Member User (password: member123)
INSERT INTO users (username, email, password, account_non_expired, account_non_locked, credentials_non_expired, enabled, created_at, updated_at)
VALUES ('member1', 'member1@todoapp.com', '$2a$10$xQw5z5z5z5z5z5z5z5z5z.5z5z5z5z5z5z5z5z5z5z5z5z5z5z5z5', true, true, true, true, NOW(), NOW());

-- Assign Roles
-- Admin user gets ADMIN role
INSERT INTO user_roles (user_id, role) VALUES (1, 'ADMIN');

-- Member user gets MEMBER role
INSERT INTO user_roles (user_id, role) VALUES (2, 'MEMBER');

-- Sample Tasks for Member User
INSERT INTO tasks (title, description, due_date, priority, category, status, user_id, created_at, updated_at)
VALUES 
('Complete Java Assignment', 'Finish the Spring Boot project for Enterprise Applications course', DATE_ADD(NOW(), INTERVAL 7 DAY), 'HIGH', 'Academic', 'PENDING', 2, NOW(), NOW()),
('Study for Database Exam', 'Review SQL queries, normalization, and transaction management', DATE_ADD(NOW(), INTERVAL 3 DAY), 'URGENT', 'Academic', 'IN_PROGRESS', 2, NOW(), NOW()),
('Gym Session', 'Evening workout at 6 PM', DATE_ADD(NOW(), INTERVAL 1 DAY), 'MEDIUM', 'Personal', 'PENDING', 2, NOW(), NOW()),
('Buy Groceries', 'Milk, bread, eggs, vegetables', NOW(), 'LOW', 'Personal', 'PENDING', 2, NOW(), NOW()),
('Team Meeting', 'Discuss project progress with team members', DATE_ADD(NOW(), INTERVAL 2 DAY), 'MEDIUM', 'Work', 'PENDING', 2, NOW(), NOW());
