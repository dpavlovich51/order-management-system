CREATE TABLE products (
  id BIGSERIAL PRIMARY KEY NOT NULL,
  sku TEXT UNIQUE NOT NULL,
  name TEXT NOT NULL,
  stock BIGINT NOT NULL
);

CREATE INDEX idx_products_sku ON products(sku);

CREATE TYPE order_status AS ENUM (
  'CREATED',
  'RESERVED',
  'FULFILLMENT_REQUESTED',
  'COMPLETED',
  'FAILED'
);

CREATE TABLE orders (
  id UUID PRIMARY KEY NOT NULL,
  shopify_order_id BIGINT UNIQUE NOT NULL,
  status order_status NOT NULL NOT NULL,
  total_price NUMERIC NOT NULL,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now()
);

CREATE TABLE order_items (
  id UUID PRIMARY KEY NOT NULL,
  order_id UUID REFERENCES orders(id) NOT NULL,
  product_id BIGINT REFERENCES products(id) NOT NULL,
  qty INT NOT NULL
);

CREATE TABLE outbox_event (
  event_id UUID PRIMARY KEY NOT NULL,
  parent_id UUID NOT NULL,
  root_id UUID NOT NULL,
  type TEXT NOT NULL,
  payload JSONB NOT NULL,
  created_at TIMESTAMP WITH TIME ZONE DEFAULT now(),
  processed BOOLEAN DEFAULT false,
  processed_at TIMESTAMP WITH TIME ZONE
);

CREATE INDEX idx_outbox_processed ON outbox_event(processed);

--Move it to tests
INSERT INTO products (sku, name, stock) VALUES ('TSHIRT-BLACK-L', 'T-shirt Black Size L', 10)
ON CONFLICT (sku) DO NOTHING;