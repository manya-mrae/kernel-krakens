# Sleepy Hollow Inn - Property Management System

A small property management system for a bed & breakfast. This system manages room bookings, guest information, pricing, and booking lifecycle.

## System Overview

Sleepy Hollow Inn is a 12-room bed & breakfast with three room types:
- Single rooms (1 guest, $80/night)
- Double rooms (2 guests, $120/night)  
- Suites (4 guests, $200/night)

The system handles:
- Room booking and availability
- Guest management and loyalty tracking
- Dynamic pricing (seasonal, length of stay, loyalty discounts)
- Booking lifecycle (pending → confirmed → checked-in → checked-out)
- Cancellations with different refund policies
- Notifications to guests and staff

## Project Structure

```
com/sleepyhollow/
├── Guest.java          - Guest information and loyalty tracking
├── Room.java           - Room details and configuration
├── Booking.java        - Booking data
├── Hotel.java          - Main PMS logic (booking operations, pricing, notifications)
└── Main.java           - Demonstration program
```

## Setup Instructions

### Prerequisites
- Java 11 or higher
- No external dependencies required (uses only standard Java library)

### Running the System

1. **Compile the code:**
```bash
./gradlew build
```

2. **Run the demonstration:**
```bash
./gradlew run
```

The demonstration program will show various booking scenarios including:
- Simple bookings in different seasons
- Long stay discounts
- Booking lifecycle (create → confirm → check-in → check-out)
- Cancellations with different policies
- Loyalty program progression

## Features

### Pricing
- **Seasonal adjustments:**
  - High season (June-August): +50%
  - Low season (November-February): -20%
  - Regular season: Base price

- **Length of stay discounts:**
  - 7-13 nights: 10% off
  - 14+ nights: 15% off

- **Loyalty program:**
  - Regular (0-2 bookings): No discount
  - Silver (3-5 bookings): 5% off
  - Gold (6+ bookings): 10% off

### Cancellation Policies
- **Flexible** (Single rooms): Full refund if cancelled 24+ hours before check-in
- **Moderate** (Double rooms): Full refund if 7+ days notice, 50% if 3-7 days, none if less
- **Strict** (Suites): 50% refund if 14+ days notice, none if less

### Booking States
- **PENDING**: Initial state when booking is created
- **CONFIRMED**: Guest has confirmed and paid deposit
- **CHECKED_IN**: Guest has arrived
- **CHECKED_OUT**: Guest has departed and booking is complete
- **CANCELLED**: Booking was cancelled

## Known Limitations

This is a proof-of-concept system with the following limitations:
- No persistent storage (data is lost when program exits)
- No user authentication or authorization
- Simplified date handling (no time zones)
- Basic error handling
- Console-based notifications only
- No concurrent booking handling
- No payment processing integration

## Future Feature Requests

The inn owner has mentioned wanting to add:
- Dynamic pricing strategies (weekend vs weekday, last-minute deals, early-bird discounts)
- Multiple cancellation policy options for guests to choose from
- Guest notification preferences (email, SMS, or both)
- Special packages (honeymoon, business traveler) with different pricing
- Group booking support with special rates

These additions would be easier with some refactoring of the current code structure.