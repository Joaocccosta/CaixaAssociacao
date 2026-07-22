-- Categories: used to group products, and control display order in the POS UI
CREATE TABLE categories (
    id          SERIAL PRIMARY KEY,
    name        TEXT NOT NULL,
    sort_order  INTEGER NOT NULL DEFAULT 0,
    active      BOOLEAN NOT NULL DEFAULT TRUE
);

-- Products: the catalog of sellable items
CREATE TABLE products (
    id           SERIAL PRIMARY KEY,
    category_id  INTEGER NOT NULL REFERENCES categories(id) ON DELETE RESTRICT,
    name         TEXT NOT NULL,
    price        NUMERIC(10, 2) NOT NULL CHECK (price >= 0),
    sort_order   INTEGER NOT NULL DEFAULT 0,
    image        TEXT,
    active       BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE INDEX idx_products_category_id ON products(category_id);

-- Orders: one row per completed sale / cart checkout
CREATE TABLE orders (
    id          SERIAL PRIMARY KEY,
    created_at  TIMESTAMPTZ NOT NULL DEFAULT now(),
    total       NUMERIC(10, 2) NOT NULL DEFAULT 0 CHECK (total >= 0)
);

CREATE INDEX idx_orders_created_at ON orders(created_at);

-- Order items: line items within an order. name_snapshot / price_snapshot
-- freeze what was actually sold, so historical orders stay accurate even
-- if a product's name or price changes later, or the product is deleted.
CREATE TABLE order_items (
    id              SERIAL PRIMARY KEY,
    order_id        INTEGER NOT NULL REFERENCES orders(id) ON DELETE CASCADE,
    product_id      INTEGER REFERENCES products(id) ON DELETE SET NULL,
    name_snapshot   TEXT NOT NULL,
    price_snapshot  NUMERIC(10, 2) NOT NULL CHECK (price_snapshot >= 0),
    quantity        INTEGER NOT NULL CHECK (quantity > 0),
    subtotal        NUMERIC(10, 2) NOT NULL CHECK (subtotal >= 0)
);

CREATE INDEX idx_order_items_order_id ON order_items(order_id);
CREATE INDEX idx_order_items_product_id ON order_items(product_id);
