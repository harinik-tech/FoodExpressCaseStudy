
-- =====================================================
-- FOOD EXPRESS DATABASE
-- COMPLETE DATABASE CREATION SCRIPT
-- =====================================================

CREATE DATABASE IF NOT EXISTS FoodExpressDB;
USE FoodExpressDB;

-- =====================================================
-- 1. DROP EXISTING TABLES
-- =====================================================

DROP TABLE IF EXISTS Delivery;
DROP TABLE IF EXISTS OrderItem;
DROP TABLE IF EXISTS `Order`;
DROP TABLE IF EXISTS MenuItem;
DROP TABLE IF EXISTS Rider;
DROP TABLE IF EXISTS Restaurant;
DROP TABLE IF EXISTS Customer;

-- =====================================================
-- 2. CUSTOMER TABLE
-- =====================================================

CREATE TABLE Customer (
    CustomerID INT PRIMARY KEY AUTO_INCREMENT,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50),
    Phone VARCHAR(15),
    Address VARCHAR(255)
);

-- =====================================================
-- 3. RESTAURANT TABLE
-- =====================================================

CREATE TABLE Restaurant (
    RestaurantID INT PRIMARY KEY AUTO_INCREMENT,
    Name VARCHAR(100) NOT NULL,
    Cuisine VARCHAR(50),
    City VARCHAR(50),
    CapacityPerHour INT
);

-- =====================================================
-- 4. MENU ITEM TABLE
-- =====================================================

CREATE TABLE MenuItem (
    ItemID INT PRIMARY KEY AUTO_INCREMENT,
    RestaurantID INT NOT NULL,
    ItemName VARCHAR(100) NOT NULL,
    Price DOUBLE NOT NULL,
    FOREIGN KEY (RestaurantID)
        REFERENCES Restaurant(RestaurantID)
);

-- =====================================================
-- 5. RIDER TABLE
-- =====================================================

CREATE TABLE Rider (
    RiderID INT PRIMARY KEY AUTO_INCREMENT,
    FirstName VARCHAR(50) NOT NULL,
    LastName VARCHAR(50),
    Phone VARCHAR(15),
    VehicleType VARCHAR(50),
    Status VARCHAR(30)
);

-- =====================================================
-- 6. ORDER TABLE
-- =====================================================

CREATE TABLE `Order` (
    OrderID INT PRIMARY KEY AUTO_INCREMENT,
    CustomerID INT NOT NULL,
    RestaurantID INT NOT NULL,
    RiderID INT,
    OrderDate DATETIME DEFAULT CURRENT_TIMESTAMP,
    Status VARCHAR(30) DEFAULT 'PLACED',
    TotalAmount DOUBLE DEFAULT 0,

    FOREIGN KEY (CustomerID)
        REFERENCES Customer(CustomerID),

    FOREIGN KEY (RestaurantID)
        REFERENCES Restaurant(RestaurantID),

    FOREIGN KEY (RiderID)
        REFERENCES Rider(RiderID)
);

-- =====================================================
-- 7. ORDER ITEM TABLE
-- =====================================================

CREATE TABLE OrderItem (
    OrderItemID INT PRIMARY KEY AUTO_INCREMENT,
    OrderID INT NOT NULL,
    ItemID INT NOT NULL,
    Quantity INT NOT NULL,

    FOREIGN KEY (OrderID)
        REFERENCES `Order`(OrderID),

    FOREIGN KEY (ItemID)
        REFERENCES MenuItem(ItemID)
);

-- =====================================================
-- 8. DELIVERY TABLE
-- =====================================================

CREATE TABLE Delivery (
    DeliveryID INT PRIMARY KEY AUTO_INCREMENT,
    OrderID INT NOT NULL UNIQUE,
    RiderID INT NOT NULL,
    DeliveryDate DATETIME DEFAULT CURRENT_TIMESTAMP,
    DeliveryStatus VARCHAR(30) DEFAULT 'PENDING',

    FOREIGN KEY (OrderID)
        REFERENCES `Order`(OrderID),

    FOREIGN KEY (RiderID)
        REFERENCES Rider(RiderID)
);

-- =====================================================
-- 9. INSERT CUSTOMER DATA
-- =====================================================

INSERT INTO Customer (FirstName, LastName, Phone, Address) VALUES
('Arun', 'Kumar', '9876543210', 'Chennai'),
('Priya', 'Sharma', '9876543211', 'Coimbatore'),
('Rahul', 'Raj', '9876543212', 'Madurai'),
('Divya', 'Suresh', '9876543213', 'Salem'),
('Karthik', 'R', '9876543214', 'Chennai'),
('Sneha', 'M', '9876543215', 'Trichy'),
('Vijay', 'K', '9876543216', 'Erode'),
('Anitha', 'P', '9876543217', 'Vellore'),
('Ajay', 'S', '9876543218', 'Tirunelveli'),
('Meena', 'R', '9876543219', 'Chennai');

-- =====================================================
-- 10. INSERT RESTAURANT DATA
-- =====================================================

INSERT INTO Restaurant (Name, Cuisine, City, CapacityPerHour) VALUES
('Annapoorna', 'South Indian', 'Coimbatore', 50),
('Saravana Bhavan', 'South Indian', 'Chennai', 60),
('A2B', 'Vegetarian', 'Chennai', 45),
('Buhari', 'Multi Cuisine', 'Chennai', 70),
('Junior Kuppanna', 'South Indian', 'Erode', 40),
('Murugan Idli Shop', 'South Indian', 'Madurai', 55),
('Dindigul Thalappakatti', 'Biryani', 'Dindigul', 65),
('Sangeetha', 'Vegetarian', 'Chennai', 50),
('SS Hyderabad Biryani', 'Biryani', 'Chennai', 70),
('Hotel Aryaas', 'South Indian', 'Salem', 35);

-- =====================================================
-- 11. INSERT MENU ITEM DATA
-- =====================================================

INSERT INTO MenuItem (RestaurantID, ItemName, Price) VALUES
(1, 'Dosa', 80),
(2, 'Idli', 40),
(3, 'Meals', 120),
(4, 'Chicken Fried Rice', 180),
(5, 'Parotta', 60),
(6, 'Mini Idli', 70),
(7, 'Chicken Biryani', 220),
(8, 'Pongal', 90),
(9, 'Mutton Biryani', 280),
(10, 'Poori', 65);

-- =====================================================
-- 12. INSERT RIDER DATA
-- =====================================================

INSERT INTO Rider (FirstName, LastName, Phone, VehicleType, Status) VALUES
('Ramesh', 'K', '9000000001', 'Bike', 'AVAILABLE'),
('Suresh', 'M', '9000000002', 'Bike', 'BUSY'),
('Manoj', 'R', '9000000003', 'Scooter', 'AVAILABLE'),
('Dinesh', 'P', '9000000004', 'Bike', 'AVAILABLE'),
('Prakash', 'S', '9000000005', 'Scooter', 'BUSY'),
('Kumar', 'V', '9000000006', 'Bike', 'AVAILABLE'),
('Bala', 'R', '9000000007', 'Bike', 'AVAILABLE'),
('Naveen', 'K', '9000000008', 'Scooter', 'OFFLINE'),
('Santhosh', 'M', '9000000009', 'Bike', 'AVAILABLE'),
('Gokul', 'P', '9000000010', 'Bike', 'AVAILABLE');

-- =====================================================
-- 13. INSERT ORDER DATA
-- =====================================================

INSERT INTO `Order`
(CustomerID, RestaurantID, RiderID, Status, TotalAmount)
VALUES
(1, 1, 1, 'PLACED', 160),
(2, 2, 2, 'DELIVERED', 120),
(3, 3, 3, 'PLACED', 240),
(4, 4, 4, 'DELIVERED', 360),
(5, 5, 5, 'PLACED', 180),
(6, 6, 6, 'DELIVERED', 140),
(7, 7, 7, 'PLACED', 440),
(8, 8, 8, 'DELIVERED', 270),
(9, 9, 9, 'PLACED', 560),
(10, 10, 10, 'DELIVERED', 195);

-- =====================================================
-- 14. INSERT ORDER ITEM DATA
-- =====================================================

INSERT INTO OrderItem (OrderID, ItemID, Quantity) VALUES
(1, 1, 2),
(2, 2, 3),
(3, 3, 2),
(4, 4, 2),
(5, 5, 3),
(6, 6, 2),
(7, 7, 2),
(8, 8, 3),
(9, 9, 2),
(10, 10, 3);

-- =====================================================
-- 15. DELIVERY TABLE
-- Leave empty for Java CRUD testing.
-- DeliveryServiceTest.java will insert records.
-- =====================================================

-- =====================================================
-- 16. VERIFY TABLES
-- =====================================================

SHOW TABLES;

-- =====================================================
-- 17. VERIFY RECORD COUNTS
-- =====================================================

SELECT COUNT(*) AS TotalCustomers FROM Customer;
SELECT COUNT(*) AS TotalRestaurants FROM Restaurant;
SELECT COUNT(*) AS TotalMenuItems FROM MenuItem;
SELECT COUNT(*) AS TotalRiders FROM Rider;
SELECT COUNT(*) AS TotalOrders FROM `Order`;
SELECT COUNT(*) AS TotalOrderItems FROM OrderItem;
SELECT COUNT(*) AS TotalDeliveries FROM Delivery;

-- =====================================================
-- 18. DISPLAY ALL TABLE DATA
-- =====================================================

SELECT * FROM Customer;
SELECT * FROM Restaurant;
SELECT * FROM MenuItem;
SELECT * FROM Rider;
SELECT * FROM `Order`;
SELECT * FROM OrderItem;
SELECT * FROM Delivery;

-- =====================================================
-- 19. DELIVERY DETAILS JOIN
-- =====================================================

SELECT
    d.DeliveryID,
    d.OrderID,
    CONCAT(r.FirstName, ' ', r.LastName) AS RiderName,
    d.DeliveryDate,
    d.DeliveryStatus
FROM Delivery d
JOIN Rider r ON d.RiderID = r.RiderID;

-- =====================================================
-- 20. TABLE STRUCTURE VERIFICATION
-- =====================================================

DESC Customer;
DESC Restaurant;
DESC MenuItem;
DESC Rider;
DESC `Order`;
DESC OrderItem;
DESC Delivery;

SHOW CREATE TABLE Delivery;
