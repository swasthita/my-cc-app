-- Sample products for testing
-- This file will be executed on startup if spring.jpa.hibernate.ddl-auto is set appropriately

INSERT INTO products (name, description, price, image_url, stock_quantity, category) VALUES
('Laptop Pro 15', 'High-performance laptop with 16GB RAM and 512GB SSD', 1299.99, 'https://images.unsplash.com/photo-1496181133206-80ce9b88a853?w=400', 50, 'Electronics'),
('Wireless Mouse', 'Ergonomic wireless mouse with precision tracking', 29.99, 'https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=400', 200, 'Electronics'),
('Mechanical Keyboard', 'RGB mechanical keyboard with Cherry MX switches', 89.99, 'https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=400', 150, 'Electronics'),
('USB-C Hub', '7-in-1 USB-C hub with HDMI and ethernet', 49.99, 'https://images.unsplash.com/photo-1625948515291-69613efd103f?w=400', 100, 'Electronics'),
('Wireless Headphones', 'Noise-cancelling Bluetooth headphones', 199.99, 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?w=400', 75, 'Electronics'),
('Smartphone Stand', 'Adjustable aluminum smartphone stand', 19.99, 'https://images.unsplash.com/photo-1601784551446-20c9e07cdbdb?w=400', 300, 'Accessories'),
('Laptop Backpack', 'Water-resistant backpack with laptop compartment', 59.99, 'https://images.unsplash.com/photo-1553062407-98eeb64c6a62?w=400', 120, 'Accessories'),
('Webcam HD', '1080p webcam with auto-focus and built-in microphone', 79.99, 'https://images.unsplash.com/photo-1587825140708-dfaf72ae4b04?w=400', 80, 'Electronics')
ON CONFLICT DO NOTHING;
