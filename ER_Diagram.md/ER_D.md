# FoodExpress ER Diagram

```mermaid

erDiagram
    CUSTOMER ||--o{ ORDER : places
    RESTAURANT ||--o{ MENU_ITEM : contains
    RESTAURANT ||--o{ ORDER : receives
    RIDER ||--o{ ORDER : delivers
    ORDER ||--|{ ORDER_ITEM : contains
    MENU_ITEM ||--o{ ORDER_ITEM : appears_in

    CUSTOMER {
        int CustomerID PK
        string FirstName
        string LastName
        string Phone
        string Address
    }

    RESTAURANT {
        int RestaurantID PK
        string Name
        string Cuisine
        string City
        int CapacityPerHour
    }

    MENU_ITEM {
        int ItemID PK
        int RestaurantID FK
        string ItemName
        decimal Price
    }

    RIDER {
        int RiderID PK
        string FirstName
        string LastName
        string VehicleType
        string Status
    }

    ORDER {
        int OrderID PK
        int CustomerID FK
        int RestaurantID FK
        int RiderID FK
        datetime OrderDate
        string Status
        decimal TotalAmount
    }

    ORDER_ITEM {
        int OrderItemID PK
        int OrderID FK
        int ItemID FK
        int Quantity
    }
