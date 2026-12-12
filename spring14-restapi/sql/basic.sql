-- SQL = Structure Query Language
-- 1. Create table, alter table
-- 2. INSERT / DELETE / UPDATE / SELECT

CREATE TABLE users (
                       id UUID,
                       full_name VARCHAR(50),
                       dob DATE,
                       status BOOLEAN,
                       PRIMARY KEY (id, full_name, dob)
);

CREATE TABLE categories
(
    id   INT4 PRIMARY KEY,
    name VARCHAR(24) UNIQUE NOT NULL,
    icon VARCHAR(255)
);

CREATE TABLE products
(
    id           SERIAL PRIMARY KEY,
    name         VARCHAR(30),
    description  TEXT,
    price        DECIMAL,
    quantity     INT4,
    is_available BOOLEAN,
    category_id  INT4,
    FOREIGN KEY (category_id) REFERENCES categories (id)
);

-- Electronics, Decorations, Accessories
INSERT INTO categories (id, name, icon)
VALUES (1, 'Electronics', 'default.png'),
       (2, 'Decorations', 'default.png'),
       (3, 'Accessories', 'default.png');

INSERT INTO categories (id, name, icon)
VALUES (4, 'Beverages', 'default.png');

DROP TABLE categories;

SELECT *
FROM categories;

INSERT INTO products (name, description, price, quantity, is_available, category_id)
VALUES ('macBook M1 Max', 'Apple Chip Silicon Second Hand',
        1500,
        1,
        true,
        1);

INSERT INTO products (name, description, price, quantity, is_available, category_id)
VALUES ('Coffee Ice Latte', 'Beverage', 4000, 5, true, 4),
       ('iPhone 17 Pro Max', 'Apple Product', 1500, 1, false, 1);

UPDATE products
SET name         = 'Cambodia Water',
    description  = 'Water with high technology',
    price        = 1000,
    quantity     = 20,
    is_available = true
WHERE id = 3;

DELETE
FROM products
WHERE id = 3;

TRUNCATE TABLE products RESTART IDENTITY;

SELECT *
FROM products
ORDER BY quantity DESC;

SELECT *
FROM products
WHERE id = 3;
