--- Insert into customers ---

INSERT INTO Customers VALUES (1, 'Ravi Kumar', 'Hyderabad');
INSERT INTO Customers VALUES (2, 'Anjali Sharma', 'Delhi');
INSERT INTO Customers VALUES (3, 'Rahul Verma', 'Mumbai');
INSERT INTO Customers VALUES (4, 'Sneha Reddy', 'Bangalore');
INSERT INTO Customers VALUES (5, 'Amit Patel', 'Ahmedabad');
INSERT INTO Customers VALUES (6, 'Pooja Singh', 'Chennai');

--- Insert into Products ---
INSERT INTO Products VALUES (101, 'Laptop', 'Electronics', 55000);
INSERT INTO Products VALUES (102, 'Smartphone', 'Electronics', 20000);
INSERT INTO Products VALUES (103, 'Headphones', 'Accessories', 2000);
INSERT INTO Products VALUES (104, 'Shoes', 'Fashion', 3000);
INSERT INTO Products VALUES (105, 'Watch', 'Fashion', 2500);
INSERT INTO Products VALUES (106, 'Backpack', 'Accessories', 1500);

--- Insert into orders ---
INSERT INTO Orders VALUES (1001, 1, TO_DATE('2026-01-10','YYYY-MM-DD'));
INSERT INTO Orders VALUES (1002, 2, TO_DATE('2026-01-15','YYYY-MM-DD'));
INSERT INTO Orders VALUES (1003, 1, TO_DATE('2026-02-05','YYYY-MM-DD'));
INSERT INTO Orders VALUES (1004, 3, TO_DATE('2026-02-20','YYYY-MM-DD'));
INSERT INTO Orders VALUES (1005, 4, TO_DATE('2026-03-12','YYYY-MM-DD'));
INSERT INTO Orders VALUES (1006, 5, TO_DATE('2026-03-18','YYYY-MM-DD'));

--- Insert into order_items ---

INSERT INTO Order_Items VALUES (1001, 101, 1); 
INSERT INTO Order_Items VALUES (1001, 103, 2); 


INSERT INTO Order_Items VALUES (1002, 102, 1); 
INSERT INTO Order_Items VALUES (1002, 104, 1); 


INSERT INTO Order_Items VALUES (1003, 101, 1); 
INSERT INTO Order_Items VALUES (1003, 106, 3); 


INSERT INTO Order_Items VALUES (1004, 105, 2); 
INSERT INTO Order_Items VALUES (1004, 103, 1); 


INSERT INTO Order_Items VALUES (1005, 104, 2); 
INSERT INTO Order_Items VALUES (1005, 106, 1); 


INSERT INTO Order_Items VALUES (1006, 102, 1); 
INSERT INTO Order_Items VALUES (1006, 105, 1); 