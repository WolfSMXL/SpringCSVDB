DROP TABLE IF EXISTS orders;

CREATE TABLE orders (
  id BIGINT PRIMARY KEY,
  customer_name VARCHAR(255),
  order_date DATE,
  amount NUMERIC(10,2),
  vip BOOLEAN);