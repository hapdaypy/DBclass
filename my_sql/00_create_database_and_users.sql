/*
  Porsche Korea DB Project - Step 00
  Database and MySQL account setup

  Run this script with a MySQL administrator account.

  Required by project:
  - Database name: DBTEST
  - Admin DB account: root / 1234
  - Salesman DB account: user1 / 1234
*/

CREATE DATABASE IF NOT EXISTS DBTEST
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_0900_ai_ci;

CREATE USER IF NOT EXISTS 'user1'@'localhost' IDENTIFIED BY '1234';

GRANT ALL PRIVILEGES ON DBTEST.* TO 'root'@'localhost';

/*
  user1 is the DB account used by the salesman program.
  Detailed "own customer / own sale only" restrictions are enforced in Java SQL
  using the logged-in salesman_id condition.
*/
REVOKE ALL PRIVILEGES, GRANT OPTION FROM 'user1'@'localhost';
GRANT SELECT, INSERT, UPDATE ON DBTEST.* TO 'user1'@'localhost';

FLUSH PRIVILEGES;

USE DBTEST;

CREATE TABLE IF NOT EXISTS users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  login_id VARCHAR(30) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  user_name VARCHAR(50) NOT NULL,
  role ENUM('ADMIN', 'SALESMAN') NOT NULL,
  phone VARCHAR(20),
  email VARCHAR(100),
  hire_date DATE,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

INSERT INTO users
  (login_id, password, user_name, role, phone, email, hire_date)
VALUES
  ('admin', '1234', '관리자', 'ADMIN', '010-1000-0001', 'admin@porsche.co.kr', '2020-01-01'),
  ('user1', '1234', '김민준', 'SALESMAN', '010-2000-0001', 'user1@porsche.co.kr', '2021-03-02'),
  ('user2', '1234', '이서준', 'SALESMAN', '010-2000-0002', 'user2@porsche.co.kr', '2022-04-11'),
  ('user3', '1234', '박도윤', 'SALESMAN', '010-2000-0003', 'user3@porsche.co.kr', '2023-02-20')
ON DUPLICATE KEY UPDATE
  password = VALUES(password),
  user_name = VALUES(user_name),
  role = VALUES(role),
  phone = VALUES(phone),
  email = VALUES(email),
  hire_date = VALUES(hire_date),
  is_active = TRUE;
