# Tourism Management System

A desktop application built with **Java Swing** and **MySQL (JDBC)** for managing a tourism business — customers, travel agents, tour packages, bookings, and payments — all through a single GUI dashboard.

## Features

The application provides a button-driven dashboard for the following operations:

### Data Entry
- **Add Customer** – register a new customer (name, email, phone, address)
- **Add Agent** – register a new travel agent with commission rate
- **Book Package** – create a booking, automatically calculating the total cost via the `Calc_Total` SQL function
- **Make Payment** – record a payment against a booking

### Reports & Queries
- View all tour packages, customers, agents, destinations, bookings, and payments
- Agents sorted by commission rate
- Packages priced above ₹30,000
- Bookings joined with customer names
- Total revenue across all payments
- Most popular package (by booking count)
- Customers with no bookings
- Top 3 most expensive packages
- Agents earning more than ₹50,000 in total sales
- View: `Completed_Bookings`
- Run all demo `SELECT` queries in sequence

### Stored Procedures & Functions
- Call `Add_Package` procedure
- Call `Update_Package_Price` procedure
- Call `GetBookingDetails` procedure
- Use `Calc_Total` function to compute booking totals

### Triggers
The database includes triggers that run automatically:
- `after_payment_insert` – marks a booking as *Paid*
- `before_booking_insert` – prevents bookings for invalid customers
- `after_booking_insert` – logs a pending payment

### One-click Setup
- **Initialize DB** button creates the database, tables, sample data, procedures, functions, and triggers directly from the app.

## Tech Stack

| Layer | Technology |
|---|---|
| GUI | Java Swing (custom gradient-themed components) |
| Database | MySQL |
| Connectivity | JDBC |
| Language | Java |

## Database Schema (Core Tables)

- `Customer`
- `Travel_Agent`
- `Tour_Package`
- `Destination`
- `Booking`
- `Payment`

Plus the `Completed_Bookings` view, stored procedures, a `Calc_Total` function, and three triggers described above.
