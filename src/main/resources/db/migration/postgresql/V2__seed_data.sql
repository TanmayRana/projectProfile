-- Flyway migration V2: Insert seed data
-- This migration populates the database with sample data

-- Insert sample users
INSERT INTO users (username, password, email, role, created_at, updated_at, is_active)
VALUES
    ('admin', 'admin123', 'admin@example.com', 'ADMIN', NOW(), NOW(), true),
    ('john_doe', 'password123', 'john@example.com', 'USER', NOW(), NOW(), true),
    ('jane_smith', 'password123', 'jane@example.com', 'CUSTOMER', NOW(), NOW(), true),
    ('mike_wilson', 'password123', 'mike@example.com', 'USER', NOW(), NOW(), true),
    ('sarah_jones', 'password123', 'sarah@example.com', 'USER', NOW(), NOW(), true),
    ('david_brown', 'password123', 'david@example.com', 'ADMIN', NOW(), NOW(), true),
    ('emily_davis', 'password123', 'emily@example.com', 'CUSTOMER', NOW(), NOW(), true),
    ('robert_miller', 'password123', 'robert@example.com', 'USER', NOW(), NOW(), true),
    ('lisa_garcia', 'password123', 'lisa@example.com', 'CUSTOMER', NOW(), NOW(), true),
    ('james_taylor', 'password123', 'james@example.com', 'USER', NOW(), NOW(), true);

-- Insert sample customers
INSERT INTO customers (name, email, phone, address, company_name, created_at, updated_at, is_active)
VALUES
    ('Acme Corporation', 'contact@acme.com', '+1-555-0100', '123 Business Ave, New York, NY 10001', 'Acme Corp', NOW(), NOW(), true),
    ('Tech Solutions Inc', 'info@techsolutions.com', '+1-555-0200', '456 Innovation Dr, San Francisco, CA 94105', 'Tech Solutions', NOW(), NOW(), true),
    ('Global Retail Ltd', 'sales@globalretail.com', '+1-555-0300', '789 Commerce St, Chicago, IL 60601', 'Global Retail', NOW(), NOW(), true),
    ('Prime Services LLC', 'support@primeservices.com', '+1-555-0400', '321 Enterprise Blvd, Austin, TX 78701', 'Prime Services', NOW(), NOW(), true),
    ('Blue Ocean Co', 'hello@blueocean.com', '+1-555-0500', '654 Marina Way, Miami, FL 33101', 'Blue Ocean', NOW(), NOW(), true),
    ('Mountain Peak Tech', 'info@mountainpeak.com', '+1-555-0600', '987 Summit Rd, Denver, CO 80201', 'Mountain Peak', NOW(), NOW(), true),
    ('Sunrise Industries', 'contact@sunrise.com', '+1-555-0700', '147 Dawn Ave, Seattle, WA 98101', 'Sunrise Industries', NOW(), NOW(), true),
    ('Starlight Corp', 'info@starlight.com', '+1-555-0800', '258 Galaxy Ln, Los Angeles, CA 90001', 'Starlight Corp', NOW(), NOW(), true),
    ('Forest Green Inc', 'sales@forestgreen.com', '+1-555-0900', '369 Woodland Dr, Portland, OR 97201', 'Forest Green', NOW(), NOW(), true),
    ('Golden Valley Enterprises', 'contact@goldenvalley.com', '+1-555-1000', '741 Gold St, Phoenix, AZ 85001', 'Golden Valley', NOW(), NOW(), true);

-- Insert sample products
INSERT INTO products (name, description, price, stock_quantity, sku, status, customer_id, created_at, updated_at)
VALUES
    ('Wireless Mouse', 'Ergonomic wireless mouse with 2.4GHz connectivity', 29.99, 150, 'WM-001', 'AVAILABLE', 1, NOW(), NOW()),
    ('Mechanical Keyboard', 'RGB mechanical keyboard with Cherry MX switches', 89.99, 75, 'MK-002', 'AVAILABLE', 1, NOW(), NOW()),
    ('USB-C Hub', '7-in-1 USB-C hub with HDMI, USB 3.0, and SD card reader', 49.99, 200, 'UCH-003', 'AVAILABLE', 1, NOW(), NOW()),
    ('27-inch Monitor', '4K UHD monitor with IPS panel', 349.99, 30, 'MON-004', 'AVAILABLE', 2, NOW(), NOW()),
    ('Webcam HD', '1080p HD webcam with built-in microphone', 59.99, 100, 'WC-005', 'AVAILABLE', 2, NOW(), NOW()),
    ('Laptop Stand', 'Adjustable aluminum laptop stand', 39.99, 120, 'LS-006', 'AVAILABLE', 3, NOW(), NOW()),
    ('Wireless Headphones', 'Noise-cancelling wireless headphones', 199.99, 50, 'WH-007', 'AVAILABLE', 3, NOW(), NOW()),
    ('Power Bank', '20000mAh portable power bank with fast charging', 44.99, 180, 'PB-008', 'AVAILABLE', 3, NOW(), NOW()),
    ('Gaming Mouse', 'High DPI gaming mouse with RGB lighting', 79.99, 90, 'GM-009', 'AVAILABLE', 4, NOW(), NOW()),
    ('SSD 1TB', 'NVMe M.2 SSD 1TB with read speed 3500MB/s', 129.99, 60, 'SSD-010', 'AVAILABLE', 4, NOW(), NOW()),
    ('Bluetooth Speaker', 'Portable waterproof Bluetooth speaker', 69.99, 140, 'BS-011', 'AVAILABLE', 5, NOW(), NOW()),
    ('Tablet Stand', 'Universal tablet stand with adjustable angle', 24.99, 250, 'TS-012', 'AVAILABLE', 5, NOW(), NOW()),
    ('Smart Watch', 'Fitness tracker with heart rate monitor', 149.99, 45, 'SW-013', 'AVAILABLE', 6, NOW(), NOW()),
    ('Phone Charger', 'Fast charging USB-C wall adapter', 19.99, 300, 'PC-014', 'AVAILABLE', 6, NOW(), NOW()),
    ('USB Flash Drive', '128GB USB 3.2 flash drive', 15.99, 400, 'UFD-015', 'AVAILABLE', 7, NOW(), NOW()),
    ('Wireless Charger', 'Qi wireless charging pad', 34.99, 160, 'WC-016', 'AVAILABLE', 7, NOW(), NOW()),
    ('External Hard Drive', '2TB external hard drive USB 3.0', 89.99, 70, 'EHD-017', 'AVAILABLE', 8, NOW(), NOW()),
    ('Webcam 4K', '4K ultra HD webcam with auto-focus', 129.99, 35, 'WC-018', 'AVAILABLE', 8, NOW(), NOW()),
    ('Desk Lamp', 'LED desk lamp with adjustable brightness', 29.99, 190, 'DL-019', 'AVAILABLE', 9, NOW(), NOW()),
    ('Ergonomic Chair', 'Mesh office chair with lumbar support', 299.99, 25, 'EC-020', 'AVAILABLE', 10, NOW(), NOW());
