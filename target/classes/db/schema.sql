-- Schema for Bug Tracker
CREATE DATABASE IF NOT EXISTS bugtracker;
USE bugtracker;

CREATE TABLE IF NOT EXISTS bugs (
  id INT PRIMARY KEY,
  title VARCHAR(255) NOT NULL,
  severity VARCHAR(20),
  assigned_to VARCHAR(100),
  status VARCHAR(50)
);

-- Sample data
INSERT INTO bugs (id, title, severity, assigned_to, status) VALUES (1, 'Sample bug', 'High', 'Alice', 'Open');
