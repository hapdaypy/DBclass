/*
  Porsche Korea DB Project - Step 02
  Sample data

  Run after:
  - 00_create_database_and_users.sql
  - 01_schema.sql

  Requirement counts covered:
  - users: 1 admin, 3 salesmen
  - car categories: 8
  - car models: 16
  - vehicle imports: 45
  - inventory vehicles: 45 total, 25 available, 20 sold
  - customers: 12
  - sales: 20
*/

USE DBTEST;

INSERT INTO users
  (login_id, password, user_name, role, phone, email, hire_date)
VALUES
  ('admin', '1234', '관리자', 'ADMIN', '010-1000-0001', 'admin@porsche.co.kr', '2020-01-01'),
  ('user1', '1234', '김민준', 'SALESMAN', '010-2000-0001', 'user1@porsche.co.kr', '2021-03-02'),
  ('user2', '1234', '이서준', 'SALESMAN', '010-2000-0002', 'user2@porsche.co.kr', '2022-04-11'),
  ('user3', '1234', '박도윤', 'SALESMAN', '010-2000-0003', 'user3@porsche.co.kr', '2023-02-20');

INSERT INTO car_categories
  (category_name, category_type, description)
VALUES
  ('911', 'SPORTS_CAR', 'Porsche representative rear-engine sports car'),
  ('718', 'SPORTS_CAR', 'Mid-engine lightweight sports car'),
  ('Boxster', 'SPORTS_CAR', 'Open-top roadster sports car'),
  ('Panamera', 'SEDAN', 'Luxury performance sedan'),
  ('Cayenne', 'SUV', 'Large luxury SUV'),
  ('Macan', 'SUV', 'Compact luxury SUV'),
  ('Taycan', 'ELECTRIC', 'Pure electric sports sedan'),
  ('Macan Electric', 'ELECTRIC', 'Pure electric compact SUV');

INSERT INTO car_models
  (category_id, model_name, model_year, engine_type, base_price, release_status, description)
VALUES
  (1, '911 Carrera', 2026, 'Gasoline', 171100000, 'ON_SALE', 'Base 911 Carrera model'),
  (1, '911 Carrera S', 2026, 'Gasoline', 194900000, 'ON_SALE', 'High performance 911 Carrera model'),
  (2, '718 Cayman', 2026, 'Gasoline', 95300000, 'ON_SALE', 'Coupe version of 718'),
  (2, '718 Cayman S', 2026, 'Gasoline', 110600000, 'ON_SALE', 'Higher output 718 Cayman'),
  (3, '718 Boxster', 2026, 'Gasoline', 98600000, 'ON_SALE', 'Roadster version of 718'),
  (3, '718 Boxster S', 2026, 'Gasoline', 114200000, 'ON_SALE', 'Higher output 718 Boxster'),
  (4, 'Panamera', 2026, 'Gasoline', 176700000, 'ON_SALE', 'Luxury performance sedan'),
  (4, 'Panamera 4', 2026, 'Gasoline', 188600000, 'ON_SALE', 'All-wheel drive Panamera'),
  (5, 'Cayenne', 2026, 'Gasoline', 133100000, 'ON_SALE', 'Large SUV base model'),
  (5, 'Cayenne S', 2026, 'Gasoline', 159900000, 'ON_SALE', 'Large SUV performance model'),
  (6, 'Macan', 2026, 'Gasoline', 85800000, 'ON_SALE', 'Compact SUV base model'),
  (6, 'Macan S', 2026, 'Gasoline', 103300000, 'ON_SALE', 'Compact SUV performance model'),
  (7, 'Taycan', 2026, 'Electric', 129900000, 'ON_SALE', 'Electric sports sedan'),
  (7, 'Taycan 4S', 2026, 'Electric', 155700000, 'ON_SALE', 'All-wheel drive electric sports sedan'),
  (8, 'Macan Electric', 2026, 'Electric', 99100000, 'ON_SALE', 'Electric compact SUV'),
  (8, 'Macan 4 Electric', 2026, 'Electric', 114500000, 'ON_SALE', 'All-wheel drive electric compact SUV');

INSERT INTO customers
  (salesman_id, customer_name, phone, email, address, birth_date, gender, memo)
VALUES
  (2, '정하준', '010-3000-0001', 'customer01@example.com', '서울시 강남구', '1984-02-11', 'M', '911 관심 고객'),
  (2, '최서연', '010-3000-0002', 'customer02@example.com', '서울시 서초구', '1990-07-24', 'F', '전기차 관심 고객'),
  (2, '강지훈', '010-3000-0003', 'customer03@example.com', '경기도 성남시', '1978-12-09', 'M', 'SUV 재구매 고객'),
  (3, '윤하린', '010-3000-0004', 'customer04@example.com', '인천시 연수구', '1989-01-15', 'F', 'Panamera 관심 고객'),
  (3, '임도현', '010-3000-0005', 'customer05@example.com', '서울시 송파구', '1982-05-30', 'M', 'Cayenne 관심 고객'),
  (3, '한서우', '010-3000-0006', 'customer06@example.com', '경기도 용인시', '1993-10-02', 'F', 'Macan 관심 고객'),
  (4, '오민재', '010-3000-0007', 'customer07@example.com', '부산시 해운대구', '1980-03-18', 'M', '718 관심 고객'),
  (4, '신유나', '010-3000-0008', 'customer08@example.com', '대구시 수성구', '1995-08-06', 'F', 'Taycan 관심 고객'),
  (4, '백시온', '010-3000-0009', 'customer09@example.com', '대전시 유성구', '1975-11-21', 'M', '법인 구매 문의'),
  (2, '문지아', '010-3000-0010', 'customer10@example.com', '서울시 마포구', '1991-04-12', 'F', 'Boxster 관심 고객'),
  (3, '서준호', '010-3000-0011', 'customer11@example.com', '광주시 서구', '1987-09-17', 'M', '911 관심 고객'),
  (4, '고은채', '010-3000-0012', 'customer12@example.com', '울산시 남구', '1992-06-27', 'F', '전기 SUV 관심 고객');

INSERT INTO vehicle_imports
  (model_id, vin, exterior_color, interior_color, import_date, import_price, import_country, import_status, note)
VALUES
  (1, 'WP0AA2A9010000001', 'Black', 'Black', '2026-01-03', 139000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (2, 'WP0AA2A9020000002', 'White', 'Red', '2026-01-04', 160000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (3, 'WP0AA2A9030000003', 'Guards Red', 'Black', '2026-01-05', 76000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (4, 'WP0AA2A9040000004', 'Yellow', 'Black', '2026-01-06', 89000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (5, 'WP0AA2A9050000005', 'Silver', 'Brown', '2026-01-07', 79000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (6, 'WP0AA2A9060000006', 'Blue', 'Black', '2026-01-08', 93000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (7, 'WP0AA2A9070000007', 'Black', 'Beige', '2026-01-09', 144000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (8, 'WP0AA2A9080000008', 'White', 'Black', '2026-01-10', 154000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (9, 'WP0AA2A9090000009', 'Grey', 'Black', '2026-01-11', 105000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (10, 'WP0AA2A9100000010', 'Black', 'Red', '2026-01-12', 131000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (11, 'WP0AA2A9110000011', 'White', 'Black', '2026-01-13', 69000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (12, 'WP0AA2A9120000012', 'Blue', 'Beige', '2026-01-14', 84000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (13, 'WP0AA2A9130000013', 'Frozen Blue', 'Black', '2026-01-15', 107000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (14, 'WP0AA2A9140000014', 'White', 'Red', '2026-01-16', 127000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (15, 'WP0AA2A9150000015', 'Grey', 'Black', '2026-01-17', 81000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (16, 'WP0AA2A9160000016', 'Black', 'Black', '2026-01-18', 94000000, 'Germany', 'READY_FOR_SALE', 'Initial import'),
  (1, 'WP0AA2A9170000017', 'Silver', 'Black', '2026-01-19', 140000000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (2, 'WP0AA2A9180000018', 'Blue', 'Red', '2026-01-20', 161000000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (3, 'WP0AA2A9190000019', 'Black', 'Black', '2026-01-21', 76500000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (4, 'WP0AA2A9200000020', 'White', 'Black', '2026-01-22', 89500000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (5, 'WP0AA2A9210000021', 'Guards Red', 'Brown', '2026-01-23', 79500000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (6, 'WP0AA2A9220000022', 'Yellow', 'Black', '2026-01-24', 93500000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (7, 'WP0AA2A9230000023', 'White', 'Beige', '2026-01-25', 145000000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (8, 'WP0AA2A9240000024', 'Black', 'Black', '2026-01-26', 155000000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (9, 'WP0AA2A9250000025', 'Blue', 'Black', '2026-01-27', 106000000, 'Germany', 'READY_FOR_SALE', 'Second import'),
  (10, 'WP0AA2A9260000026', 'Grey', 'Red', '2026-02-01', 132000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (11, 'WP0AA2A9270000027', 'Black', 'Black', '2026-02-02', 69500000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (12, 'WP0AA2A9280000028', 'White', 'Beige', '2026-02-03', 84500000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (13, 'WP0AA2A9290000029', 'Frozen Blue', 'Black', '2026-02-04', 108000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (14, 'WP0AA2A9300000030', 'Black', 'Red', '2026-02-05', 128000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (15, 'WP0AA2A9310000031', 'Silver', 'Black', '2026-02-06', 81500000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (16, 'WP0AA2A9320000032', 'White', 'Black', '2026-02-07', 94500000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (1, 'WP0AA2A9330000033', 'Black', 'Brown', '2026-02-08', 141000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (2, 'WP0AA2A9340000034', 'White', 'Red', '2026-02-09', 162000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (3, 'WP0AA2A9350000035', 'Guards Red', 'Black', '2026-02-10', 77000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (4, 'WP0AA2A9360000036', 'Yellow', 'Black', '2026-02-11', 90000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (5, 'WP0AA2A9370000037', 'Silver', 'Brown', '2026-02-12', 80000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (6, 'WP0AA2A9380000038', 'Blue', 'Black', '2026-02-13', 94000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (7, 'WP0AA2A9390000039', 'Black', 'Beige', '2026-02-14', 146000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (8, 'WP0AA2A9400000040', 'White', 'Black', '2026-02-15', 156000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (9, 'WP0AA2A9410000041', 'Grey', 'Black', '2026-02-16', 107000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (10, 'WP0AA2A9420000042', 'Black', 'Red', '2026-02-17', 133000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (11, 'WP0AA2A9430000043', 'White', 'Black', '2026-02-18', 70000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (12, 'WP0AA2A9440000044', 'Blue', 'Beige', '2026-02-19', 85000000, 'Germany', 'READY_FOR_SALE', 'Sold unit'),
  (13, 'WP0AA2A9450000045', 'Frozen Blue', 'Black', '2026-02-20', 109000000, 'Germany', 'READY_FOR_SALE', 'Sold unit');

INSERT INTO inventory_vehicles
  (import_id, stock_number, location, listed_price, mileage, stock_status, registered_date)
VALUES
  (1, 'STK-2026-0001', 'Seoul Gangnam Showroom', 171100000, 12, 'AVAILABLE', '2026-01-10'),
  (2, 'STK-2026-0002', 'Seoul Gangnam Showroom', 194900000, 8, 'AVAILABLE', '2026-01-11'),
  (3, 'STK-2026-0003', 'Seoul Seocho Showroom', 95300000, 15, 'AVAILABLE', '2026-01-12'),
  (4, 'STK-2026-0004', 'Seoul Seocho Showroom', 110600000, 10, 'AVAILABLE', '2026-01-13'),
  (5, 'STK-2026-0005', 'Busan Showroom', 98600000, 6, 'AVAILABLE', '2026-01-14'),
  (6, 'STK-2026-0006', 'Busan Showroom', 114200000, 11, 'AVAILABLE', '2026-01-15'),
  (7, 'STK-2026-0007', 'Seoul Gangnam Showroom', 176700000, 9, 'AVAILABLE', '2026-01-16'),
  (8, 'STK-2026-0008', 'Seoul Gangnam Showroom', 188600000, 13, 'AVAILABLE', '2026-01-17'),
  (9, 'STK-2026-0009', 'Daegu Showroom', 133100000, 14, 'AVAILABLE', '2026-01-18'),
  (10, 'STK-2026-0010', 'Daegu Showroom', 159900000, 7, 'AVAILABLE', '2026-01-19'),
  (11, 'STK-2026-0011', 'Daejeon Showroom', 85800000, 18, 'AVAILABLE', '2026-01-20'),
  (12, 'STK-2026-0012', 'Daejeon Showroom', 103300000, 17, 'AVAILABLE', '2026-01-21'),
  (13, 'STK-2026-0013', 'Seoul Seocho Showroom', 129900000, 5, 'AVAILABLE', '2026-01-22'),
  (14, 'STK-2026-0014', 'Seoul Seocho Showroom', 155700000, 9, 'AVAILABLE', '2026-01-23'),
  (15, 'STK-2026-0015', 'Busan Showroom', 99100000, 20, 'AVAILABLE', '2026-01-24'),
  (16, 'STK-2026-0016', 'Busan Showroom', 114500000, 16, 'AVAILABLE', '2026-01-25'),
  (17, 'STK-2026-0017', 'Seoul Gangnam Showroom', 172500000, 10, 'AVAILABLE', '2026-01-26'),
  (18, 'STK-2026-0018', 'Seoul Gangnam Showroom', 196000000, 8, 'AVAILABLE', '2026-01-27'),
  (19, 'STK-2026-0019', 'Seoul Seocho Showroom', 96000000, 12, 'AVAILABLE', '2026-01-28'),
  (20, 'STK-2026-0020', 'Seoul Seocho Showroom', 111500000, 9, 'AVAILABLE', '2026-01-29'),
  (21, 'STK-2026-0021', 'Busan Showroom', 99500000, 6, 'AVAILABLE', '2026-01-30'),
  (22, 'STK-2026-0022', 'Busan Showroom', 115000000, 11, 'AVAILABLE', '2026-01-31'),
  (23, 'STK-2026-0023', 'Seoul Gangnam Showroom', 178000000, 9, 'AVAILABLE', '2026-02-01'),
  (24, 'STK-2026-0024', 'Seoul Gangnam Showroom', 190000000, 13, 'AVAILABLE', '2026-02-02'),
  (25, 'STK-2026-0025', 'Daegu Showroom', 134000000, 14, 'AVAILABLE', '2026-02-03'),
  (26, 'STK-2026-0026', 'Daegu Showroom', 161000000, 7, 'SOLD', '2026-02-04'),
  (27, 'STK-2026-0027', 'Daejeon Showroom', 86500000, 18, 'SOLD', '2026-02-05'),
  (28, 'STK-2026-0028', 'Daejeon Showroom', 104000000, 17, 'SOLD', '2026-02-06'),
  (29, 'STK-2026-0029', 'Seoul Seocho Showroom', 130500000, 5, 'SOLD', '2026-02-07'),
  (30, 'STK-2026-0030', 'Seoul Seocho Showroom', 157000000, 9, 'SOLD', '2026-02-08'),
  (31, 'STK-2026-0031', 'Busan Showroom', 100000000, 20, 'SOLD', '2026-02-09'),
  (32, 'STK-2026-0032', 'Busan Showroom', 115000000, 16, 'SOLD', '2026-02-10'),
  (33, 'STK-2026-0033', 'Seoul Gangnam Showroom', 173000000, 10, 'SOLD', '2026-02-11'),
  (34, 'STK-2026-0034', 'Seoul Gangnam Showroom', 197500000, 8, 'SOLD', '2026-02-12'),
  (35, 'STK-2026-0035', 'Seoul Seocho Showroom', 96500000, 12, 'SOLD', '2026-02-13'),
  (36, 'STK-2026-0036', 'Seoul Seocho Showroom', 112000000, 9, 'SOLD', '2026-02-14'),
  (37, 'STK-2026-0037', 'Busan Showroom', 100500000, 6, 'SOLD', '2026-02-15'),
  (38, 'STK-2026-0038', 'Busan Showroom', 115500000, 11, 'SOLD', '2026-02-16'),
  (39, 'STK-2026-0039', 'Seoul Gangnam Showroom', 179000000, 9, 'SOLD', '2026-02-17'),
  (40, 'STK-2026-0040', 'Seoul Gangnam Showroom', 191000000, 13, 'SOLD', '2026-02-18'),
  (41, 'STK-2026-0041', 'Daegu Showroom', 135000000, 14, 'SOLD', '2026-02-19'),
  (42, 'STK-2026-0042', 'Daegu Showroom', 162000000, 7, 'SOLD', '2026-02-20'),
  (43, 'STK-2026-0043', 'Daejeon Showroom', 87000000, 18, 'SOLD', '2026-02-21'),
  (44, 'STK-2026-0044', 'Daejeon Showroom', 104500000, 17, 'SOLD', '2026-02-22'),
  (45, 'STK-2026-0045', 'Seoul Seocho Showroom', 131000000, 5, 'SOLD', '2026-02-23');

INSERT INTO sales
  (vehicle_id, customer_id, salesman_id, sale_date, sale_price, payment_method, discount_amount, delivery_date, sale_memo)
VALUES
  (26, 1, 2, '2026-03-01', 158000000, 'FINANCE', 3000000, '2026-03-05', 'Cayenne S sale'),
  (27, 2, 2, '2026-03-02', 85000000, 'CARD', 1500000, '2026-03-06', 'Macan sale'),
  (28, 3, 2, '2026-03-03', 102000000, 'LEASE', 2000000, '2026-03-07', 'Macan S sale'),
  (29, 4, 3, '2026-03-04', 128000000, 'FINANCE', 2500000, '2026-03-08', 'Taycan sale'),
  (30, 5, 3, '2026-03-05', 154000000, 'CASH', 3000000, '2026-03-09', 'Taycan 4S sale'),
  (31, 6, 3, '2026-03-06', 98500000, 'CARD', 1500000, '2026-03-10', 'Macan Electric sale'),
  (32, 7, 4, '2026-03-07', 112000000, 'FINANCE', 3000000, '2026-03-11', 'Macan 4 Electric sale'),
  (33, 8, 4, '2026-03-08', 170000000, 'LEASE', 3000000, '2026-03-12', '911 Carrera sale'),
  (34, 9, 4, '2026-03-09', 193000000, 'CASH', 4500000, '2026-03-13', '911 Carrera S sale'),
  (35, 10, 2, '2026-03-10', 95000000, 'CARD', 1500000, '2026-03-14', '718 Cayman sale'),
  (36, 11, 3, '2026-03-11', 109000000, 'FINANCE', 3000000, '2026-03-15', '718 Cayman S sale'),
  (37, 12, 4, '2026-03-12', 98500000, 'LEASE', 2000000, '2026-03-16', '718 Boxster sale'),
  (38, 1, 2, '2026-03-13', 113000000, 'FINANCE', 2500000, '2026-03-17', '718 Boxster S sale'),
  (39, 4, 3, '2026-03-14', 176000000, 'CASH', 3000000, '2026-03-18', 'Panamera sale'),
  (40, 7, 4, '2026-03-15', 187000000, 'FINANCE', 4000000, '2026-03-19', 'Panamera 4 sale'),
  (41, 2, 2, '2026-03-16', 132000000, 'LEASE', 3000000, '2026-03-20', 'Cayenne sale'),
  (42, 5, 3, '2026-03-17', 158500000, 'FINANCE', 3500000, '2026-03-21', 'Cayenne S sale'),
  (43, 8, 4, '2026-03-18', 85500000, 'CARD', 1500000, '2026-03-22', 'Macan sale'),
  (44, 3, 2, '2026-03-19', 102500000, 'FINANCE', 2000000, '2026-03-23', 'Macan S sale'),
  (45, 6, 3, '2026-03-20', 128500000, 'LEASE', 2500000, '2026-03-24', 'Taycan sale');
