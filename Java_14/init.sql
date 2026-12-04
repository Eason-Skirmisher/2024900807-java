CREATE TABLE drink (
    id          varchar(3) PRIMARY KEY,
    name        varchar(60) NOT NULL,
    kind        varchar(20) NOT NULL,
    price_m_fen integer NOT NULL
);

CREATE TABLE topping (
    code      varchar(10) PRIMARY KEY,
    price_fen integer NOT NULL
);

CREATE TABLE customer (
    id   bigserial PRIMARY KEY,
    name varchar(60) NOT NULL,
    type varchar(20) NOT NULL
);

CREATE TABLE customer_order (
    id           bigserial PRIMARY KEY,
    customer_id  bigint NOT NULL REFERENCES customer(id),
    status       varchar(20) NOT NULL,
    subtotal_fen integer NOT NULL DEFAULT 0,
    discount_fen integer NOT NULL DEFAULT 0,
    total_fen    integer NOT NULL DEFAULT 0,
    promotion    varchar(20) NOT NULL DEFAULT 'NONE',
    created_at   timestamp NOT NULL DEFAULT now()
);

CREATE TABLE cup (
    id        bigserial PRIMARY KEY,
    order_id  bigint NOT NULL REFERENCES customer_order(id),
    drink_id  varchar(3) NOT NULL REFERENCES drink(id),
    size      varchar(1) NOT NULL,
    ice       varchar(10) NOT NULL,
    toppings  varchar(60) NOT NULL DEFAULT '',
    price_fen integer NOT NULL
);

INSERT INTO drink (id, name, kind, price_m_fen) VALUES
    ('D01', 'Classic Milk Tea', 'DRINK', 1400),
    ('D02', 'Taro Milk Tea', 'DRINK', 1700),
    ('D03', 'Mango Fruit Tea', 'FRUIT_TEA', 1800),
    ('D04', 'Lemon Green Tea', 'FRUIT_TEA', 1200),
    ('D05', 'Strawberry Smoothie', 'SMOOTHIE', 2200);

INSERT INTO topping (code, price_fen) VALUES
    ('PEARL', 200), ('COCONUT', 200), ('PUDDING', 300), ('REDBEAN', 200);