-- ============================================================
-- BookNet PostgreSQL Schema
-- Run this ONCE to create the database
-- ============================================================

-- Create database (run as superuser)
-- CREATE DATABASE booknet_db;
-- \c booknet_db

-- ── Users ────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS users (
    id            BIGSERIAL PRIMARY KEY,
    first_name    VARCHAR(100) NOT NULL,
    last_name     VARCHAR(100) NOT NULL,
    email         VARCHAR(255) NOT NULL UNIQUE,
    password      VARCHAR(255) NOT NULL,
    phone         VARCHAR(20),
    address       TEXT,
    city          VARCHAR(100),
    pin_code      VARCHAR(10),
    role          VARCHAR(20)  NOT NULL DEFAULT 'USER',
    created_at    TIMESTAMP    DEFAULT NOW(),
    updated_at    TIMESTAMP    DEFAULT NOW()
);

-- ── Books ─────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS books (
    id             BIGSERIAL PRIMARY KEY,
    title          VARCHAR(255)   NOT NULL,
    author         VARCHAR(255)   NOT NULL,
    price          NUMERIC(10,2)  NOT NULL,
    genre          VARCHAR(100)   NOT NULL,
    rating         NUMERIC(3,1),
    description    TEXT,
    badge          VARCHAR(50),
    cover_color    VARCHAR(20),
    isbn           VARCHAR(20),
    publisher      VARCHAR(255),
    pages          INT,
    stock_quantity INT            NOT NULL DEFAULT 0,
    active         BOOLEAN        NOT NULL DEFAULT TRUE,
    created_at     TIMESTAMP      DEFAULT NOW(),
    updated_at     TIMESTAMP      DEFAULT NOW()
);

-- ── Orders ────────────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS orders (
    id               BIGSERIAL PRIMARY KEY,
    order_number     VARCHAR(30)   NOT NULL UNIQUE,
    user_id          BIGINT        REFERENCES users(id),
    subtotal         NUMERIC(12,2) NOT NULL,
    tax              NUMERIC(12,2) NOT NULL,
    total            NUMERIC(12,2) NOT NULL,
    status           VARCHAR(20)   NOT NULL DEFAULT 'PROCESSING',
    shipping_address TEXT,
    shipping_city    VARCHAR(100),
    shipping_pin     VARCHAR(10),
    created_at       TIMESTAMP     DEFAULT NOW()
);

-- ── Order Items ───────────────────────────────────────────────
CREATE TABLE IF NOT EXISTS order_items (
    id          BIGSERIAL PRIMARY KEY,
    order_id    BIGINT        REFERENCES orders(id) ON DELETE CASCADE,
    book_id     BIGINT        REFERENCES books(id),
    quantity    INT           NOT NULL,
    unit_price  NUMERIC(10,2) NOT NULL,
    line_total  NUMERIC(12,2) NOT NULL
);

-- ── Indexes ───────────────────────────────────────────────────
CREATE INDEX IF NOT EXISTS idx_books_genre      ON books(genre);
CREATE INDEX IF NOT EXISTS idx_books_active     ON books(active);
CREATE INDEX IF NOT EXISTS idx_orders_user      ON orders(user_id);
CREATE INDEX IF NOT EXISTS idx_orders_status    ON orders(status);
CREATE INDEX IF NOT EXISTS idx_orders_created   ON orders(created_at);
CREATE INDEX IF NOT EXISTS idx_order_items_ord  ON order_items(order_id);
CREATE INDEX IF NOT EXISTS idx_order_items_book ON order_items(book_id);

-- ── Trigger: update updated_at automatically ──────────────────
CREATE OR REPLACE FUNCTION update_updated_at()
RETURNS TRIGGER AS $$
BEGIN
    NEW.updated_at = NOW();
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER set_users_updated_at
    BEFORE UPDATE ON users
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();

CREATE TRIGGER set_books_updated_at
    BEFORE UPDATE ON books
    FOR EACH ROW EXECUTE FUNCTION update_updated_at();
