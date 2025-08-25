-- Insert into suppliers
INSERT INTO suppliers (id, username) VALUES ('7b8f4a1e-2c9d-4e5f-a123-4567890abcde', 'john.smith');
INSERT INTO suppliers (id, username) VALUES ('9c2d6b3f-1e8a-4f7b-b234-5678901bcdef', 'alice.jonson');
INSERT INTO suppliers (id, username) VALUES ('4e9a7c5d-3f2b-4a8c-c345-6789012cdef0', 'charlie.williams');

-- Insert into categories
INSERT INTO categories (id, category_name) VALUES ('a1b2c3d4-e5f6-4a7b-8901-23456789abcd', 'Electronics');
INSERT INTO categories (id, category_name) VALUES ('b2c3d4e5-f6a7-4b8c-9012-3456789bcdef', 'Furniture');
INSERT INTO categories (id, category_name) VALUES ('c3d4e5f6-a7b8-4c9d-0123-4567890cdef1', 'Accessories');

-- Insert into attribute_keys (linked to categories via attribute_key column)
INSERT INTO attribute_keys (id, key, attribute_key) VALUES ('d4e5f6a7-b8c9-4d0e-1234-5678901def23', 'Color', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO attribute_keys (id, key, attribute_key) VALUES ('e5f6a7b8-c9d0-4e1f-2345-6789012ef345', 'Material', 'b2c3d4e5-f6a7-4b8c-9012-3456789bcdef');
INSERT INTO attribute_keys (id, key, attribute_key) VALUES ('f6a7b8c9-d0e1-4f2a-3456-7890123f4567', 'Brand', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');

-- Insert into attribute_values (linked to attribute_keys)
INSERT INTO attribute_values (id, value, attribute_id) VALUES ('a7b8c9d0-e1f2-4a3b-4567-8901234f5678', 'Black', 'd4e5f6a7-b8c9-4d0e-1234-5678901def23');
INSERT INTO attribute_values (id, value, attribute_id) VALUES ('b8c9d0e1-f2a3-4b4c-5678-9012345f6789', 'Leather', 'e5f6a7b8-c9d0-4e1f-2345-6789012ef345');
INSERT INTO attribute_values (id, value, attribute_id) VALUES ('c9d0e1f2-a3b4-4c5d-6789-0123456f789a', 'TechTrend', 'f6a7b8c9-d0e1-4f2a-3456-7890123f4567');

-- Insert into products with category_id
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('1a2b3c4d-5e6f-4a7b-8901-23456789def0', 'Laptop Pro', 1200.50, 150, '7b8f4a1e-2c9d-4e5f-a123-4567890abcde', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('2b3c4d5e-6f7a-4b8c-9012-3456789ef012', 'Ergonomic Chair', 250.75, 500, '9c2d6b3f-1e8a-4f7b-b234-5678901bcdef', 'b2c3d4e5-f6a7-4b8c-9012-3456789bcdef');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('3c4d5e6f-7a8b-4c9d-0123-4567890f1234', 'Wireless Mouse', 35.99, 1000, '4e9a7c5d-3f2b-4a8c-c345-6789012cdef0', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('4d5e6f7a-8b9c-4d0e-1234-5678901f2345', 'Mechanical Keyboard', 89.00, 750, '7b8f4a1e-2c9d-4e5f-a123-4567890abcde', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('5e6f7a8b-9c0d-4e1f-2345-6789012f3456', '4K Monitor', 450.25, 200, '7b8f4a1e-2c9d-4e5f-a123-4567890abcde', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('6f7a8b9c-0d1e-4f2a-3456-7890123f4567', 'Noise-Cancelling Headphones', 199.99, 300, '4e9a7c5d-3f2b-4a8c-c345-6789012cdef0', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('7a8b9c0d-1e2f-4a3b-4567-8901234f5678', 'USB-C Hub', 45.50, 800, '4e9a7c5d-3f2b-4a8c-c345-6789012cdef0', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('8b9c0d1e-2f3a-4b4c-5678-9012345f6789', 'Portable SSD 1TB', 110.00, 400, '7b8f4a1e-2c9d-4e5f-a123-4567890abcde', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('9c0d1e2f-3a4b-4c5d-6789-0123456f789a', 'Webcam HD', 65.75, 600, '4e9a7c5d-3f2b-4a8c-c345-6789012cdef0', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');
INSERT INTO products (id, product_name, product_price, product_quantity, supplier_id, category_id)
VALUES ('0d1e2f3a-4b5c-4d6e-7890-1234567f89ab', 'Smart Speaker', 99.99, 250, '9c2d6b3f-1e8a-4f7b-b234-5678901bcdef', 'a1b2c3d4-e5f6-4a7b-8901-23456789abcd');