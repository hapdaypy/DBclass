/*
  Porsche Korea DB Project
  Database reset script

  This script keeps the DBTEST database itself,
  then rebuilds all views, tables, and sample data.

  Run after 00_create_database_and_users.sql, or run with an account that can use DBTEST.
*/

USE DBTEST;

SET FOREIGN_KEY_CHECKS = 0;

DROP VIEW IF EXISTS v_salesman_performance;
DROP VIEW IF EXISTS v_category_statistics;
DROP VIEW IF EXISTS v_unsold_inventory;
DROP VIEW IF EXISTS v_available_vehicles;
DROP VIEW IF EXISTS v_all_inventory;
DROP VIEW IF EXISTS v_all_imports;
DROP VIEW IF EXISTS v_all_sales;

DROP TABLE IF EXISTS sales;
DROP TABLE IF EXISTS inventory_vehicles;
DROP TABLE IF EXISTS vehicle_imports;
DROP TABLE IF EXISTS customers;
DROP TABLE IF EXISTS car_models;
DROP TABLE IF EXISTS car_categories;
DROP TABLE IF EXISTS users;

SET FOREIGN_KEY_CHECKS = 1;

CREATE TABLE users (
  user_id INT AUTO_INCREMENT PRIMARY KEY,
  login_id VARCHAR(30) NOT NULL UNIQUE,
  password VARCHAR(100) NOT NULL,
  user_name VARCHAR(50) NOT NULL,
  role ENUM('ADMIN', 'SALESMAN') NOT NULL,
  phone VARCHAR(20),
  email VARCHAR(100),
  hire_date DATE,
  is_active BOOLEAN NOT NULL DEFAULT TRUE,
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE car_categories (
  category_id INT AUTO_INCREMENT PRIMARY KEY,
  category_name VARCHAR(50) NOT NULL UNIQUE,
  category_type ENUM('SPORTS_CAR', 'SEDAN', 'SUV', 'ELECTRIC') NOT NULL,
  description VARCHAR(300)
);

CREATE TABLE car_models (
  model_id INT AUTO_INCREMENT PRIMARY KEY,
  category_id INT NOT NULL,
  model_name VARCHAR(80) NOT NULL,
  model_year INT NOT NULL,
  engine_type VARCHAR(50) NOT NULL,
  base_price DECIMAL(12, 0) NOT NULL,
  release_status ENUM('ON_SALE', 'DISCONTINUED') NOT NULL DEFAULT 'ON_SALE',
  description VARCHAR(300),
  CONSTRAINT uq_car_model UNIQUE (category_id, model_name, model_year),
  CONSTRAINT chk_model_year CHECK (model_year >= 2000),
  CONSTRAINT chk_base_price CHECK (base_price > 0),
  CONSTRAINT fk_car_models_category
    FOREIGN KEY (category_id)
    REFERENCES car_categories(category_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

CREATE TABLE customers (
  customer_id INT AUTO_INCREMENT PRIMARY KEY,
  salesman_id INT NOT NULL,
  customer_name VARCHAR(50) NOT NULL,
  phone VARCHAR(20) NOT NULL UNIQUE,
  email VARCHAR(100),
  address VARCHAR(200),
  birth_date DATE,
  gender ENUM('M', 'F', 'OTHER'),
  registered_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  memo VARCHAR(300),
  CONSTRAINT fk_customers_salesman
    FOREIGN KEY (salesman_id)
    REFERENCES users(user_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

CREATE TABLE vehicle_imports (
  import_id INT AUTO_INCREMENT PRIMARY KEY,
  model_id INT NOT NULL,
  vin VARCHAR(30) NOT NULL UNIQUE,
  exterior_color VARCHAR(40) NOT NULL,
  interior_color VARCHAR(40) NOT NULL,
  import_date DATE NOT NULL,
  import_price DECIMAL(12, 0) NOT NULL,
  import_country VARCHAR(50) NOT NULL,
  importer_name VARCHAR(80) NOT NULL DEFAULT 'Porsche Korea',
  import_status ENUM('IMPORTED', 'INSPECTING', 'READY_FOR_SALE') NOT NULL DEFAULT 'IMPORTED',
  note VARCHAR(300),
  CONSTRAINT chk_import_price CHECK (import_price > 0),
  CONSTRAINT fk_vehicle_imports_model
    FOREIGN KEY (model_id)
    REFERENCES car_models(model_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

CREATE TABLE inventory_vehicles (
  vehicle_id INT AUTO_INCREMENT PRIMARY KEY,
  import_id INT NOT NULL UNIQUE,
  stock_number VARCHAR(30) NOT NULL UNIQUE,
  location VARCHAR(80) NOT NULL,
  listed_price DECIMAL(12, 0) NOT NULL,
  mileage INT NOT NULL DEFAULT 0,
  stock_status ENUM('AVAILABLE', 'RESERVED', 'SOLD') NOT NULL DEFAULT 'AVAILABLE',
  registered_date DATE NOT NULL,
  updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  CONSTRAINT chk_listed_price CHECK (listed_price > 0),
  CONSTRAINT chk_mileage CHECK (mileage >= 0),
  CONSTRAINT fk_inventory_import
    FOREIGN KEY (import_id)
    REFERENCES vehicle_imports(import_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

CREATE TABLE sales (
  sale_id INT AUTO_INCREMENT PRIMARY KEY,
  vehicle_id INT NOT NULL UNIQUE,
  customer_id INT NOT NULL,
  salesman_id INT NOT NULL,
  sale_date DATE NOT NULL,
  sale_price DECIMAL(12, 0) NOT NULL,
  payment_method ENUM('CASH', 'CARD', 'FINANCE', 'LEASE') NOT NULL,
  discount_amount DECIMAL(12, 0) NOT NULL DEFAULT 0,
  delivery_date DATE,
  sale_memo VARCHAR(300),
  created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT chk_sale_price CHECK (sale_price > 0),
  CONSTRAINT chk_discount_amount CHECK (discount_amount >= 0),
  CONSTRAINT fk_sales_vehicle
    FOREIGN KEY (vehicle_id)
    REFERENCES inventory_vehicles(vehicle_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT,
  CONSTRAINT fk_sales_customer
    FOREIGN KEY (customer_id)
    REFERENCES customers(customer_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT,
  CONSTRAINT fk_sales_salesman
    FOREIGN KEY (salesman_id)
    REFERENCES users(user_id)
    ON UPDATE CASCADE
    ON DELETE RESTRICT
);

CREATE INDEX idx_users_role ON users(role);
CREATE INDEX idx_models_category ON car_models(category_id);
CREATE INDEX idx_customers_salesman ON customers(salesman_id);
CREATE INDEX idx_imports_model ON vehicle_imports(model_id);
CREATE INDEX idx_imports_date ON vehicle_imports(import_date);
CREATE INDEX idx_inventory_status ON inventory_vehicles(stock_status);
CREATE INDEX idx_sales_salesman ON sales(salesman_id);
CREATE INDEX idx_sales_customer ON sales(customer_id);
CREATE INDEX idx_sales_date ON sales(sale_date);

/*
  After rebuilding the schema, load sample data and views.

  Load sample data and views by running these files manually:
  1. 02_sample_data.sql
  2. 03_views_and_statistics.sql
*/
