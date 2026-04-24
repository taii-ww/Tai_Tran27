-- ============================================
-- POS APP - SQL Server Version
-- Chuyển từ MySQL sang Microsoft SQL Server
-- ============================================

-- Tạo và dùng database
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'pos_app')
    CREATE DATABASE pos_app;
GO
USE pos_app;
GO

-- ============================================
-- XÓA BẢNG CŨ (nếu chạy lại) - đúng thứ tự FK
-- ============================================
IF OBJECT_ID('audit_logs',    'U') IS NOT NULL DROP TABLE audit_logs;
IF OBJECT_ID('user_sessions', 'U') IS NOT NULL DROP TABLE user_sessions;
IF OBJECT_ID('payments',      'U') IS NOT NULL DROP TABLE payments;
IF OBJECT_ID('stock_out',     'U') IS NOT NULL DROP TABLE stock_out;
IF OBJECT_ID('stock_in',      'U') IS NOT NULL DROP TABLE stock_in;
IF OBJECT_ID('invoice_items', 'U') IS NOT NULL DROP TABLE invoice_items;
IF OBJECT_ID('invoices',      'U') IS NOT NULL DROP TABLE invoices;
IF OBJECT_ID('discounts',     'U') IS NOT NULL DROP TABLE discounts;
IF OBJECT_ID('tables',        'U') IS NOT NULL DROP TABLE [tables];
IF OBJECT_ID('customers',     'U') IS NOT NULL DROP TABLE customers;
IF OBJECT_ID('products',      'U') IS NOT NULL DROP TABLE products;
IF OBJECT_ID('categories',    'U') IS NOT NULL DROP TABLE categories;
IF OBJECT_ID('employees',     'U') IS NOT NULL DROP TABLE employees;
IF OBJECT_ID('roles',         'U') IS NOT NULL DROP TABLE roles;
IF OBJECT_ID('settings',      'U') IS NOT NULL DROP TABLE settings;
GO

-- ============================================
-- TẠO BẢNG
-- ============================================

-- Bảng chức vụ
CREATE TABLE roles (
    id   INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(50) NOT NULL
);
GO

-- Bảng nhân viên
CREATE TABLE employees (
    id       INT IDENTITY(1,1) PRIMARY KEY,
    name     NVARCHAR(100),
    username NVARCHAR(50) UNIQUE,
    password NVARCHAR(255),
    role_id  INT,
    phone    NVARCHAR(20),
    email    NVARCHAR(100),
    FOREIGN KEY (role_id) REFERENCES roles(id)
);
GO

-- Bảng phân loại sản phẩm
CREATE TABLE categories (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    name        NVARCHAR(100),
    description NVARCHAR(MAX),
    created_at  DATETIME DEFAULT GETDATE(),
    updated_at  DATETIME DEFAULT GETDATE()   -- SQL Server không có ON UPDATE, xử lý bằng trigger bên dưới
);
GO

-- Bảng sản phẩm
CREATE TABLE products (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    barcode     NVARCHAR(100) UNIQUE,
    name        NVARCHAR(100),
    price       DECIMAL(10,2),
    quantity    INT,
    image_path  NVARCHAR(255),
    category_id INT,
    created_at  DATETIME DEFAULT GETDATE(),
    version     INT DEFAULT 1,              -- Đã gộp luôn cột version (thay cho ALTER TABLE ở dưới)
    FOREIGN KEY (category_id) REFERENCES categories(id)
);
GO

-- Bảng khách hàng
CREATE TABLE customers (
    id      INT IDENTITY(1,1) PRIMARY KEY,
    name    NVARCHAR(100),
    phone   NVARCHAR(20),
    email   NVARCHAR(100),
    address NVARCHAR(MAX),
    version INT DEFAULT 1
);
GO

-- Bảng bàn  ('tables' là từ khóa reserved trong SQL Server, phải dùng [tables])
CREATE TABLE [tables] (
    id         INT IDENTITY(1,1) PRIMARY KEY,
    name       NVARCHAR(50),
    status     NVARCHAR(20) CHECK (status IN ('available', 'occupied', 'reserved')),
    created_at DATETIME DEFAULT GETDATE(),
    updated_at DATETIME DEFAULT GETDATE()
);
GO

-- Bảng khuyến mãi
CREATE TABLE discounts (
    id            INT IDENTITY(1,1) PRIMARY KEY,
    code          NVARCHAR(50),
    description   NVARCHAR(MAX),
    discount_type NVARCHAR(10) CHECK (discount_type IN ('percent', 'amount')),
    value         DECIMAL(10,2),
    start_date    DATETIME,
    end_date      DATETIME,
    active        BIT DEFAULT 1            -- BOOLEAN → BIT  (1=true, 0=false)
);
GO

-- Bảng hóa đơn
CREATE TABLE invoices (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    customer_id INT,
    employee_id INT,
    table_id    INT,
    discount_id INT,
    total       DECIMAL(12,2),
    created_at  DATETIME DEFAULT GETDATE(),
    version     INT DEFAULT 1,
    FOREIGN KEY (customer_id) REFERENCES customers(id),
    FOREIGN KEY (employee_id) REFERENCES employees(id),
    FOREIGN KEY (table_id)    REFERENCES [tables](id),
    FOREIGN KEY (discount_id) REFERENCES discounts(id)
);
GO

-- Bảng chi tiết hóa đơn
CREATE TABLE invoice_items (
    id         INT IDENTITY(1,1) PRIMARY KEY,
    invoice_id INT,
    product_id INT,
    quantity   INT,
    unit_price DECIMAL(10,2),
    FOREIGN KEY (invoice_id) REFERENCES invoices(id),
    FOREIGN KEY (product_id) REFERENCES products(id)
);
GO

-- Bảng nhập kho
CREATE TABLE stock_in (
    id         INT IDENTITY(1,1) PRIMARY KEY,
    product_id INT,
    quantity   INT,
    note       NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (product_id) REFERENCES products(id)
);
GO

-- Bảng xuất kho
CREATE TABLE stock_out (
    id         INT IDENTITY(1,1) PRIMARY KEY,
    product_id INT,
    quantity   INT,
    note       NVARCHAR(MAX),
    created_at DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (product_id) REFERENCES products(id)
);
GO

-- Bảng thanh toán
CREATE TABLE payments (
    id         INT IDENTITY(1,1) PRIMARY KEY,
    invoice_id INT,
    method     NVARCHAR(10) CHECK (method IN ('cash', 'card', 'momo', 'zalo', 'vnpay')),
    amount     DECIMAL(10,2),
    paid_at    DATETIME DEFAULT GETDATE(),
    note       NVARCHAR(MAX),
    FOREIGN KEY (invoice_id) REFERENCES invoices(id)
);
GO

-- Bảng cấu hình hệ thống
CREATE TABLE settings (
    id               INT PRIMARY KEY,
    store_name       NVARCHAR(100),
    address          NVARCHAR(MAX),
    phone            NVARCHAR(20),
    email            NVARCHAR(100),
    logo_path        NVARCHAR(MAX),
    tax_rate         DECIMAL(5,2),
    currency         NVARCHAR(10),
    invoice_prefix   NVARCHAR(20),
    printer_name     NVARCHAR(100),
    default_language NVARCHAR(10),
    backup_path      NVARCHAR(MAX),
    created_at       DATETIME DEFAULT GETDATE(),
    updated_at       DATETIME DEFAULT GETDATE()
);
GO

-- Quản lý phiên đăng nhập
CREATE TABLE user_sessions (
    id            INT IDENTITY(1,1) PRIMARY KEY,
    employee_id   INT,
    session_token NVARCHAR(255) UNIQUE,
    login_time    DATETIME DEFAULT GETDATE(),
    logout_time   DATETIME,
    ip_address    NVARCHAR(45),
    device_info   NVARCHAR(MAX),
    FOREIGN KEY (employee_id) REFERENCES employees(id)
);
GO

-- Ghi lịch sử thao tác (Audit Log)
CREATE TABLE audit_logs (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    employee_id INT,
    action_type NVARCHAR(10) CHECK (action_type IN ('INSERT', 'UPDATE', 'DELETE', 'LOGIN', 'LOGOUT')),
    table_name  NVARCHAR(100),
    record_id   INT,
    action_time DATETIME DEFAULT GETDATE(),
    old_data    NVARCHAR(MAX),
    new_data    NVARCHAR(MAX),
    created_at  DATETIME DEFAULT GETDATE(),
    FOREIGN KEY (employee_id) REFERENCES employees(id)
);
GO

-- ============================================
-- TRIGGER tự cập nhật updated_at (thay ON UPDATE CURRENT_TIMESTAMP của MySQL)
-- ============================================

CREATE TRIGGER trg_categories_updated_at
ON categories AFTER UPDATE
AS BEGIN
    UPDATE categories
    SET updated_at = GETDATE()
    FROM categories c
    INNER JOIN inserted i ON c.id = i.id;
END;
GO

CREATE TRIGGER trg_tables_updated_at
ON [tables] AFTER UPDATE
AS BEGIN
    UPDATE [tables]
    SET updated_at = GETDATE()
    FROM [tables] t
    INNER JOIN inserted i ON t.id = i.id;
END;
GO

CREATE TRIGGER trg_settings_updated_at
ON settings AFTER UPDATE
AS BEGIN
    UPDATE settings
    SET updated_at = GETDATE()
    FROM settings s
    INNER JOIN inserted i ON s.id = i.id;
END;
GO

-- ============================================
-- DỮ LIỆU MẪU
-- ============================================

-- Vai trò
INSERT INTO roles (name) VALUES (N'Admin');
INSERT INTO roles (name) VALUES (N'Nhân viên');
GO

-- Nhân viên
INSERT INTO employees (name, username, password, role_id, phone, email)
VALUES (N'Quản trị viên', 'admin', 'admin123', 1, '0869938981', '04dkhoa04@gmail.com');
GO

-- Cài đặt hệ thống   (NOW() → GETDATE(),  DATE_ADD → DATEADD)
INSERT INTO settings (id, store_name, address, phone, email, logo_path, tax_rate, currency, invoice_prefix, printer_name, default_language, backup_path, created_at, updated_at)
VALUES (
    1,
    N'POS - Quản lý bán hàng',
    N'Số Nhà 4B66, Ngõ 296 Ngô Gia Tự, Phường Cát Bi, Quận Hải An, Hải Phòng',
    '0869938981',
    'info@abcshop.vn',
    'logo.png',
    10,
    'VND',
    'INV-',
    'Printer_POS_1',
    'VI',
    'D:/POS/backup/',
    GETDATE(),
    GETDATE()
);
GO

-- Phân loại sản phẩm
INSERT INTO categories (name, description)
VALUES
    (N'Trà sữa',      N'Các loại trà sữa truyền thống'),
    (N'Đồ uống khác', N'Cà phê, sinh tố, nước trái cây');
GO

-- Sản phẩm
INSERT INTO products (barcode, image_path, name, price, quantity, category_id)
VALUES
    ('BC123456789', 'caphe.png',   N'Cà phê đen',        25000, 100, 2),
    ('BC123456788', 'thaixanh.png',N'Trà sữa thái xanh', 30000, 80,  1),
    ('BC123456787', 'bo.png',      N'Sinh tố bơ',         35000, 50,  2);
GO

-- Khách hàng
INSERT INTO customers (name, phone, email, address)
VALUES
    (N'Nguyễn Văn A', '0901234567', 'a@gmail.com', N'12 Nguyễn Trãi, Q1'),
    (N'Trần Thị B',   '0907654321', 'b@gmail.com', N'56 Lê Lợi, Q3');
GO

-- Bàn
INSERT INTO [tables] (name, status)
VALUES (N'Bàn 1', 'available'), (N'Bàn 2', 'occupied');
GO

-- Khuyến mãi   (DATE_ADD(NOW(), INTERVAL 30 DAY) → DATEADD(DAY, 30, GETDATE()))
INSERT INTO discounts (code, description, discount_type, value, start_date, end_date)
VALUES ('SALE10', N'Giảm 10% toàn bộ hóa đơn', 'percent', 10, GETDATE(), DATEADD(DAY, 30, GETDATE()));
GO

-- Hóa đơn
INSERT INTO invoices (customer_id, employee_id, table_id, discount_id, total)
VALUES (1, 1, 1, 1, 55000);
GO

-- Chi tiết hóa đơn
INSERT INTO invoice_items (invoice_id, product_id, quantity, unit_price)
VALUES
    (1, 1, 1, 25000),
    (1, 2, 1, 30000);
GO

-- Thanh toán
INSERT INTO payments (invoice_id, method, amount)
VALUES (1, 'cash', 55000);
GO

-- Nhập kho
INSERT INTO stock_in (product_id, quantity, note)
VALUES
    (1, 50, N'Nhập lô mới tháng 4'),
    (2, 30, N'Nhập thêm do sắp hết');
GO

-- Xuất kho
INSERT INTO stock_out (product_id, quantity, note)
VALUES
    (1, 5, N'Xuất cho chi nhánh 2'),
    (3, 2, N'Xuất nhầm cần kiểm tra');
GO

-- Lịch sử thao tác
INSERT INTO audit_logs (employee_id, action_type, table_name, record_id, action_time, old_data, new_data, created_at)
VALUES
    (1, 'INSERT', 'products', 4, '2025-04-20 20:55:20', NULL, N'{"id":4,"barcode":"BC439689289","name":"Khoai Tây","price":35000.0,"quantity":100,"imagePath":"khoaitay.png"}', '2025-04-20 20:55:20'),
    (1, 'DELETE', 'products', 4, '2025-04-20 20:59:20', N'{"id":4,"barcode":"BC439689289","name":"Khoai Tây","price":35000.0,"quantity":100,"imagePath":"khoaitay.png"}', NULL, '2025-04-20 20:59:20');
GO

-- ============================================
-- KIỂM TRA DỮ LIỆU (tuỳ chọn, bỏ comment nếu cần)
-- ============================================
-- SELECT * FROM roles;
-- SELECT * FROM employees;
-- SELECT * FROM categories;
-- SELECT * FROM products;
-- SELECT * FROM customers;
-- SELECT * FROM [tables];
-- SELECT * FROM discounts;
-- SELECT * FROM invoices;
-- SELECT * FROM invoice_items;
-- SELECT * FROM payments;
-- SELECT * FROM stock_in;
-- SELECT * FROM stock_out;
-- SELECT * FROM settings;
-- SELECT * FROM audit_logs;