CREATE DATABASE store_db;

USE store_db;

CREATE TABLE products (
    product_id INT PRIMARY KEY,
    product_name VARCHAR(100),
    category VARCHAR(50),
    price DOUBLE,
    stock_quantity INT
);
INSERT INTO products (product_id, product_name, category, price, stock_quantity)
VALUES (201, 'Laptop', 'Electronics', 45000, 10);
SELECT * FROM products
WHERE price > 1000;
UPDATE products
SET stock_quantity = 25
WHERE product_id = 201;