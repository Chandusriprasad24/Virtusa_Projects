
----Creation of customers table ----
create table customers(customer_id Number primary key,name varchar2(40),city varchar2(40));

----Creation of Products table ----
create table products(product_id Number primary key ,name varchar2(40),category varchar2(20),price Number); 



---creation of orders table-----
create table orders(order_id Number primary key,customer_id Number,order_date date,
    CONSTRAINT fk_customer
    foreign key (customer_id) references customers(customer_id)
    on delete cascade
);


----creation f order_items table ----

create table order_items(order_id Number,product_id Number,quantity Number check (quantity>0),
    constraint fk_order_items
    primary key (order_id, product_id),

    constraint fk_orders
    foreign key (order_id)
    references orders(order_id)
    on delete cascade,

    constraint fk_products
    foreign key (product_id)
    references products(product_id)
    on delete cascade
);

-- INDEXES (for performance improvement)
CREATE INDEX idx_customer_id ON Orders(customer_id);
CREATE INDEX idx_product_id ON Order_Items(product_id);
