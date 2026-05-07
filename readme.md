# Food Ordering System

## Requirement Gathering / Analysis

### User Features
- User Registration
- User Login
- Role-Based Access
    - Customer
    - Restaurant
    - Admin

### Customer Features
- Browse Restaurants
- View Menu Items
- Add Items to Cart
- Place Order
- Cancel Order
- Track Order Status
- Receive Notifications
- Order History

### Restaurant Features
- Manage Menu
    - Add Items
    - Update Items
    - Delete Items
- View Incoming Orders
- Accept / Reject Orders
- Update Order Status
    - Pending
    - Accepted
    - Preparing
    - Ready
    - Delivered
    - Cancelled
- Restaurant Account Management

### Admin Features
- View All Customers
- View All Orders
- Admin Dashboard

---

# Feasibility Analysis

## Included Features
- View Total Orders
- View Revenue Summary
- View Active Restaurants
- Location Tracking
- Export Reports
- Online Payment

## Next Phase Features
- Reply to Reviews
- Discount Coupons
- Ratings & Reviews
- Search Filters

---

# Tech Stack

- Java
- SQL

---

# Project Duration

- 1 Month

---

# Features

## Login & Access
- Login Feature
- Role-Based Access

---

# Customer

- Browse Restaurants
- View Menu Items
- Add Items to Cart
- Place Order
- View Order Summary
- Cancel Order
- Track Order Status
- Receive Notifications for Order Updates

---

# Restaurant

- Restaurant Account Creation
- Add Menu Items
- Update Menu Items
- View Incoming Orders
- Accept / Reject Orders
- Update Order Status

---

# Admin

- Manage Restaurant Accounts
- View All Users
- View All Orders
- Dashboard
- Total Orders
- Revenue Summary
- Active Restaurants

---

# Model Classes

## 1. USER Table

| Field | Type |
|---|---|
| id | Long |
| name | String |
| email | String |
| phone | String |
| password | String (hashed) |
| created_at | Long |
| role | ENUM('customer','admin','restaurant') |
| status | ENUM('active','inactive','suspend') |

---

## 2. RESTAURANTS Table

| Field | Type |
|---|---|
| id | Long |
| user_id | FK - USER.id |
| name | String |
| address | String |
| status | ENUM('active','inactive','suspend') |
| admin_id | FK - ADMIN.id |
| created_at | Long |

---

## 3. MENU_ITEMS Table

| Field | Type |
|---|---|
| item_id | Long |
| restaurant_id | FK - RESTAURANTS.id |
| item_name | String |
| description | String |
| price | Long |
| category | String |
| availability_status | ENUM('available','unavailable') |

---

## 4. ADMINS Table

| Field | Type |
|---|---|
| admin_id | Long |
| created_at | Long |

---

## 5. ORDERS Table

| Field | Type |
|---|---|
| order_id | Long |
| user_id | FK - USER.id |
| restaurant_id | FK - RESTAURANTS.id |
| total_amount | Long |
| order_status | ENUM('accepted','preparing','ready','delivered','cancelled') |
| order_time | Long |
| delivery_address | String |

---

## 6. ORDER_ITEMS Table

| Field | Type |
|---|---|
| order_item_id | Long |
| order_id | FK - ORDERS.order_id |
| item_id | FK - MENU_ITEMS.item_id |
| quantity | Long |
| price | Long |

---

## 7. NOTIFICATIONS Table

| Field | Type |
|---|---|
| notification_id | Long |
| user_id | FK - USER.id |
| restaurant_id | FK - RESTAURANTS.id |
| message | String |
| notification_status | ENUM('read','unread') |
| created_at | Long |

---

## 8. LOGIN_REQUEST Table

| Field | Type |
|---|---|
| email | String |
| password | String |