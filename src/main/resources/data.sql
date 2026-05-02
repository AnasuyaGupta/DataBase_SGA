CREATE DATABASE IF NOT EXISTS employeedb;

USE employeedb;

CREATE TABLE IF NOT EXISTS department (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100),
    location VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS employee (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    salary DOUBLE,
    department_id BIGINT,
    FOREIGN KEY (department_id) REFERENCES department(id)
);

-- Insert Departments first
INSERT INTO department (id, name, location) VALUES (1, 'Engineering', 'New York') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO department (id, name, location) VALUES (2, 'HR', 'Chicago') ON DUPLICATE KEY UPDATE name=name;
INSERT INTO department (id, name, location) VALUES (3, 'Sales', 'San Francisco') ON DUPLICATE KEY UPDATE name=name;

-- Insert Employees
INSERT INTO employee (id, name, email, salary, department_id) VALUES (1, 'John Doe', 'john.doe@example.com', 85000.0, 1) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (2, 'Jane Smith', 'jane.smith@example.com', 95000.0, 1) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (3, 'Alice Johnson', 'alice.j@example.com', 75000.0, 2) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (4, 'Bob Williams', 'bob.w@example.com', 80000.0, 3) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (5, 'Charlie Brown', 'charlie.b@example.com', 90000.0, 1) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (6, 'David Miller', 'david.m@example.com', 72000.0, 2) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (7, 'Eve Davis', 'eve.d@example.com', 88000.0, 3) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (8, 'Frank Wilson', 'frank.w@example.com', 92000.0, 1) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (9, 'Grace Lee', 'grace.l@example.com', 71000.0, 2) ON DUPLICATE KEY UPDATE name=name;
INSERT INTO employee (id, name, email, salary, department_id) VALUES (10, 'Henry Taylor', 'henry.t@example.com', 86000.0, 3) ON DUPLICATE KEY UPDATE name=name;
