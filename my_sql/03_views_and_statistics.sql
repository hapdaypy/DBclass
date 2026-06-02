/*
  Porsche Korea DB Project - Step 03
  Views and statistics queries

  Run after:
  - 00_create_database_and_users.sql
  - 01_schema.sql
  - 02_sample_data.sql
*/

USE DBTEST;

DROP VIEW IF EXISTS v_salesman_performance;
DROP VIEW IF EXISTS v_category_statistics;
DROP VIEW IF EXISTS v_unsold_inventory;
DROP VIEW IF EXISTS v_available_vehicles;
DROP VIEW IF EXISTS v_all_inventory;
DROP VIEW IF EXISTS v_all_imports;
DROP VIEW IF EXISTS v_all_sales;

CREATE VIEW v_all_imports AS
SELECT
  vi.import_id,
  vi.vin,
  cc.category_name,
  cc.category_type,
  cm.model_name,
  cm.model_year,
  vi.exterior_color,
  vi.interior_color,
  vi.import_date,
  vi.import_price,
  vi.import_country,
  vi.importer_name,
  vi.import_status,
  vi.note
FROM vehicle_imports vi
JOIN car_models cm ON vi.model_id = cm.model_id
JOIN car_categories cc ON cm.category_id = cc.category_id;

CREATE VIEW v_all_inventory AS
SELECT
  iv.vehicle_id,
  iv.stock_number,
  vi.vin,
  cc.category_name,
  cc.category_type,
  cm.model_name,
  cm.model_year,
  vi.exterior_color,
  vi.interior_color,
  iv.location,
  iv.listed_price,
  iv.mileage,
  iv.stock_status,
  iv.registered_date
FROM inventory_vehicles iv
JOIN vehicle_imports vi ON iv.import_id = vi.import_id
JOIN car_models cm ON vi.model_id = cm.model_id
JOIN car_categories cc ON cm.category_id = cc.category_id;

CREATE VIEW v_available_vehicles AS
SELECT
  vehicle_id,
  stock_number,
  vin,
  category_name,
  category_type,
  model_name,
  model_year,
  exterior_color,
  interior_color,
  location,
  listed_price,
  mileage,
  registered_date
FROM v_all_inventory
WHERE stock_status = 'AVAILABLE';

CREATE VIEW v_unsold_inventory AS
SELECT
  vehicle_id,
  stock_number,
  vin,
  category_name,
  model_name,
  exterior_color,
  location,
  listed_price,
  stock_status,
  registered_date
FROM v_all_inventory
WHERE stock_status <> 'SOLD';

CREATE VIEW v_all_sales AS
SELECT
  s.sale_id,
  s.sale_date,
  s.vehicle_id,
  iv.stock_number,
  vi.vin,
  cc.category_name,
  cm.model_name,
  c.customer_id,
  c.customer_name,
  c.phone AS customer_phone,
  u.user_id AS salesman_id,
  u.user_name AS salesman_name,
  s.sale_price,
  s.discount_amount,
  s.payment_method,
  s.delivery_date,
  s.sale_memo
FROM sales s
JOIN inventory_vehicles iv ON s.vehicle_id = iv.vehicle_id
JOIN vehicle_imports vi ON iv.import_id = vi.import_id
JOIN car_models cm ON vi.model_id = cm.model_id
JOIN car_categories cc ON cm.category_id = cc.category_id
JOIN customers c ON s.customer_id = c.customer_id
JOIN users u ON s.salesman_id = u.user_id;

CREATE VIEW v_category_statistics AS
SELECT
  cc.category_id,
  cc.category_name,
  cc.category_type,
  COUNT(DISTINCT vi.import_id) AS import_count,
  COALESCE(SUM(vi.import_price), 0) AS total_import_amount,
  COUNT(DISTINCT s.sale_id) AS sale_count,
  COALESCE(SUM(s.sale_price), 0) AS total_sale_amount,
  COALESCE(SUM(s.sale_price - vi.import_price), 0) AS estimated_profit
FROM car_categories cc
JOIN car_models cm ON cc.category_id = cm.category_id
LEFT JOIN vehicle_imports vi ON cm.model_id = vi.model_id
LEFT JOIN inventory_vehicles iv ON vi.import_id = iv.import_id
LEFT JOIN sales s ON iv.vehicle_id = s.vehicle_id
GROUP BY
  cc.category_id,
  cc.category_name,
  cc.category_type;

CREATE VIEW v_salesman_performance AS
SELECT
  u.user_id AS salesman_id,
  u.login_id,
  u.user_name AS salesman_name,
  COUNT(s.sale_id) AS sale_count,
  COALESCE(SUM(s.sale_price), 0) AS total_sale_amount,
  COALESCE(AVG(s.sale_price), 0) AS average_sale_price,
  COALESCE(SUM(s.discount_amount), 0) AS total_discount_amount
FROM users u
LEFT JOIN sales s ON u.user_id = s.salesman_id
WHERE u.role = 'SALESMAN'
GROUP BY
  u.user_id,
  u.login_id,
  u.user_name;

/*
  Useful test queries for MySQL Workbench.
  Select and run one query at a time after creating the views.
*/

-- 1. Show all tables.
SELECT 'users' AS table_name, COUNT(*) AS row_count FROM users
UNION ALL
SELECT 'car_categories', COUNT(*) FROM car_categories
UNION ALL
SELECT 'car_models', COUNT(*) FROM car_models
UNION ALL
SELECT 'vehicle_imports', COUNT(*) FROM vehicle_imports
UNION ALL
SELECT 'inventory_vehicles', COUNT(*) FROM inventory_vehicles
UNION ALL
SELECT 'customers', COUNT(*) FROM customers
UNION ALL
SELECT 'sales', COUNT(*) FROM sales;

-- 2. Available vehicles.
SELECT * FROM v_available_vehicles ORDER BY listed_price;

-- 3. Available vehicles by price range.
SELECT *
FROM v_available_vehicles
WHERE listed_price BETWEEN 100000000 AND 150000000
ORDER BY listed_price;

-- 4. All import history.
SELECT * FROM v_all_imports ORDER BY import_date, import_id;

-- 5. Category import and sales statistics.
SELECT * FROM v_category_statistics ORDER BY category_id;

-- 6. Salesman performance.
SELECT * FROM v_salesman_performance ORDER BY total_sale_amount DESC;

-- 7. Unsold inventory count and details.
SELECT stock_status, COUNT(*) AS vehicle_count
FROM v_unsold_inventory
GROUP BY stock_status;

SELECT * FROM v_unsold_inventory ORDER BY registered_date, vehicle_id;

-- 8. Salesman user1 own customers.
SELECT *
FROM customers
WHERE salesman_id = (
  SELECT user_id
  FROM users
  WHERE login_id = 'user1'
);

-- 9. Salesman user1 own sales.
SELECT *
FROM v_all_sales
WHERE salesman_id = (
  SELECT user_id
  FROM users
  WHERE login_id = 'user1'
)
ORDER BY sale_date;
