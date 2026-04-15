-- Top selling products --

select p.name as Product_name,
    sum(oi.quantity) as total_sold
    from products p 
    join order_items oi on 
    p.product_id = oi.product_id
    group by p.name
    order by total_cost desc;

-- Identify most valueable customers --
select c.name as customer_name,
    sum(p.price*oi.quantity) as total_spent
    from customers c
    join orders o on c.customer_id=o.customer_id
    join order_items oi on o.order_id=oi.order_id
    join products p on p.product_id=oi.product_id
    group by c.name
    order by total_spent desc;

 -- Monthly revenue calculation --
select to_char(o.order_date,'YYYY-MM') as month,
    sum(p.price*oi.quantity) as Revenue
    from orders o
    join order_items oi on o.order_id=oi.order_id
    join products p on p.product_id=oi.product_id
    group by to_char(o.order_date,'YYYY-MM')
    order by month;

-- Category-wise revenue --
select p.category,
    sum(oi.quantity) as quantity_sold,
    sum(p.price*oi.quantity) as total_revenue
    from products p
    join order_items oi on oi.product_id=p.product_id
    group by p.category
    order by total_revenue desc;

 
-- Inactive Customers --
SELECT c.customer_id,
       c.name
FROM Customers c
LEFT JOIN Orders o ON c.customer_id = o.customer_id
WHERE o.order_id IS NULL;