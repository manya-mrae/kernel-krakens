# 1. Actors:

### 1.1 Customer:

- Browses the menu
- Places orders
- Updates orders
- Pays online

### 1.2 Staff

- Prepares orders
- Manages menu:
  - Add item and price
  - Update item and price
  - Remove item and price

### 1.3 Payment Service

- Processes payments and refunds

# 2. Use Cases

- Browse Menu
  : Customer views available snacks/drinks
- Place Order
  : Customer selects items, system calculates total, applies discounts, processes payment, and issues confirmation
- Update Order
  : Customer modifies order (before the preparation starts)
- Prepare Order
  : Staff changes order status (in progress/ready)
- Manage Menu
  Staff manages menu items (add, update, remove)

# 3. System Responsibilities

- Store and present menu items, with:
  - names,
  - descriptions,
  - prices
- create and store orders, link them to a single customer.
- Handle:
  - payment integration
  - Calculating totals
  - applying discounts
- Allow modification of orders before preparation starts.
- Track order status:
  - created
  - in progress
  - ready
- Allow staff to manage menu items.
- Communicate with Payment Service

# 4. Main Entities (Classes)

### 4.1 Customer

- Attributes:

  - name
  - email
  - customerID

- Relationships:
  -> Orders

### 4.2 Order

- Attributes:

  - orderID
  - status
  - totalPrice
  - discountApplied

- Relationships:
  - -> belongs to a single Customer
  - -> has many OrderItems

### 4.3 OrderItem

- Attributes:

  - quantity
  - subtotal

- Relationships:
  - ->linked to one MenuItem

### 4.4 MenuItem

- Attributes:

  - itemID
  - name
  - description
  - price

- Relationships:
  - -> can be in multiple OrderItems

### 4.5 Staff

- Attributes:

  - staffID
  - name

- Responsibilities:
  - update order status
  - manage menu

### 4.6 Payment

- Attributes:

  - paymentID
  - amount
  - status:
    - pending
    - confirmed
    - failed
    - refunded

- Relationships:
  - -> belongs to an Order
  - -> processed through PaymentService

### 4.7 PaymentService

- Provides API for processing payments and refunds.

# 5. Relations:

### 5.1 Customer <-> Order:

- 1-to-many (one customer can have many orders).

### 5.2 Order <-> OrderItem

- 1-to-many (an order has many items).

### 5.3 OrderItem <-> MenuItem

- many-to-1 (each order item references a menu item).

### 5.4 Order <-> Payment

- 1-to-1 (each order has one payment).
