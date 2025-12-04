package com.sleepyhollow;

import java.time.LocalDate;

/**
 * Demonstration program for Sleepy Hollow Inn PMS.
 * Shows the system in action with various booking scenarios.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sleepy Hollow Inn - Property Management System ===\n");
        
        // Create hotel
        Hotel hotel = new Hotel("Sleepy Hollow Inn");
        
        // Add rooms
        hotel.addRoom(new Room(101, "SINGLE"));
        hotel.addRoom(new Room(102, "SINGLE"));
        hotel.addRoom(new Room(201, "DOUBLE"));
        hotel.addRoom(new Room(202, "DOUBLE"));
        hotel.addRoom(new Room(301, "SUITE"));
        hotel.addRoom(new Room(302, "SUITE"));
        
        System.out.println("Hotel setup complete. Rooms:");
        for (Room room : hotel.getRooms()) {
            System.out.println("  " + room);
        }
        System.out.println();
        
        // Create guests
        Guest alice = new Guest("Alice Johnson", "alice@email.com", "555-0101");
        Guest bob = new Guest("Bob Smith", "bob@email.com", "555-0102");
        Guest carol = new Guest("Carol Williams", "carol@email.com", "555-0103");
        
        System.out.println("=== Scenario 1: Simple Booking (Regular Season, Short Stay) ===");
        try {
            Room room101 = hotel.getRooms().get(0);
            LocalDate checkIn1 = LocalDate.of(2026, 3, 15);
            LocalDate checkOut1 = LocalDate.of(2026, 3, 18);
            
            Booking booking1 = hotel.createBooking(alice, room101, checkIn1, checkOut1);
            System.out.println("Created: " + booking1);
            
            hotel.confirmBooking(booking1);
            System.out.println("Status after confirm: " + booking1.getStatus());
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("=== Scenario 2: High Season Booking with Long Stay Discount ===");
        try {
            Room room201 = hotel.getRooms().get(2);
            LocalDate checkIn2 = LocalDate.of(2026, 7, 1); // High season
            LocalDate checkOut2 = LocalDate.of(2026, 7, 15); // 14 nights
            
            Booking booking2 = hotel.createBooking(bob, room201, checkIn2, checkOut2);
            System.out.println("Created: " + booking2);
            System.out.println("Price calculation: Base=$120/night * 14 nights * 1.5 (high season) * 0.85 (14+ nights discount)");
            
            hotel.confirmBooking(booking2);
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("=== Scenario 3: Low Season Suite Booking ===");
        try {
            Room suite301 = hotel.getRooms().get(4);
            LocalDate checkIn3 = LocalDate.of(2025, 12, 10); // Low season
            LocalDate checkOut3 = LocalDate.of(2025, 12, 17); // 7 nights
            
            Booking booking3 = hotel.createBooking(carol, suite301, checkIn3, checkOut3);
            System.out.println("Created: " + booking3);
            System.out.println("Price calculation: Base=$200/night * 7 nights * 0.80 (low season) * 0.90 (7+ nights discount)");
            
            hotel.confirmBooking(booking3);
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("=== Scenario 4: Booking Lifecycle (Confirm -> Check In -> Check Out) ===");
        try {
            Room room102 = hotel.getRooms().get(1);
            LocalDate checkIn4 = LocalDate.now();
            LocalDate checkOut4 = LocalDate.now().plusDays(2);
            
            Booking booking4 = hotel.createBooking(alice, room102, checkIn4, checkOut4);
            System.out.println("Created: " + booking4);
            System.out.println("Current status: " + booking4.getStatus());
            
            hotel.confirmBooking(booking4);
            System.out.println("After confirm: " + booking4.getStatus());
            
            hotel.checkIn(booking4);
            System.out.println("After check-in: " + booking4.getStatus());
            
            hotel.checkOut(booking4);
            System.out.println("After check-out: " + booking4.getStatus());
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("=== Scenario 5: Cancellation with Different Policies ===");
        
        // Flexible policy (SINGLE room)
        System.out.println("\n--- Flexible Policy (Single Room) ---");
        try {
            Room room101 = hotel.getRooms().get(0);
            LocalDate checkIn5a = LocalDate.now().plusDays(5);
            LocalDate checkOut5a = checkIn5a.plusDays(3);
            
            Booking booking5a = hotel.createBooking(alice, room101, checkIn5a, checkOut5a);
            hotel.confirmBooking(booking5a);
            System.out.println("Booking created 5 days in advance: " + booking5a);
            
            double refund5a = hotel.cancelBooking(booking5a);
            System.out.println("Cancelled with 5 days notice. Refund: $" + refund5a);
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Moderate policy (DOUBLE room)
        System.out.println("--- Moderate Policy (Double Room) ---");
        try {
            Room room201 = hotel.getRooms().get(2);
            LocalDate checkIn5b = LocalDate.now().plusDays(5);
            LocalDate checkOut5b = checkIn5b.plusDays(3);
            
            Booking booking5b = hotel.createBooking(bob, room201, checkIn5b, checkOut5b);
            hotel.confirmBooking(booking5b);
            System.out.println("Booking created 5 days in advance: " + booking5b);
            
            double refund5b = hotel.cancelBooking(booking5b);
            System.out.println("Cancelled with 5 days notice. Refund: $" + refund5b + " (50% refund for moderate policy)");
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // Strict policy (SUITE)
        System.out.println("--- Strict Policy (Suite) ---");
        try {
            Room suite301 = hotel.getRooms().get(4);
            LocalDate checkIn5c = LocalDate.now().plusDays(10);
            LocalDate checkOut5c = checkIn5c.plusDays(3);
            
            Booking booking5c = hotel.createBooking(carol, suite301, checkIn5c, checkOut5c);
            hotel.confirmBooking(booking5c);
            System.out.println("Booking created 10 days in advance: " + booking5c);
            
            double refund5c = hotel.cancelBooking(booking5c);
            System.out.println("Cancelled with 10 days notice. Refund: $" + refund5c + " (No refund for strict policy)");
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("=== Scenario 6: Loyalty Program ===");
        // Simulate Alice becoming a loyal customer
        Guest loyalGuest = new Guest("David Miller", "david@email.com", "555-0104");
        
        try {
            Room room102 = hotel.getRooms().get(1);
            
            // Make several bookings and complete them to build loyalty
            for (int i = 0; i < 3; i++) {
                LocalDate checkIn = LocalDate.now().plusDays(30 + (i * 10));
                LocalDate checkOut = checkIn.plusDays(2);
                
                Booking b = hotel.createBooking(loyalGuest, room102, checkIn, checkOut);
                hotel.confirmBooking(b);
                hotel.checkIn(b);
                hotel.checkOut(b);
                System.out.println("Completed booking " + (i + 1) + " - Loyalty level: " + loyalGuest.getLoyaltyLevel());
            }
            
            System.out.println("\nNow booking with SILVER status:");
            LocalDate finalCheckIn = LocalDate.of(2026, 4, 1);
            LocalDate finalCheckOut = LocalDate.of(2026, 4, 4);
            Booking finalBooking = hotel.createBooking(loyalGuest, room102, finalCheckIn, finalCheckOut);
            System.out.println("Booking with loyalty discount: " + finalBooking);
            System.out.println("Guest loyalty level: " + loyalGuest.getLoyaltyLevel());
            System.out.println();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        System.out.println("=== Summary ===");
        System.out.println("Total bookings: " + hotel.getBookings().size());
        System.out.println("Active bookings: " + hotel.getActiveBookings().size());
        System.out.println("\nAll bookings:");
        for (Booking b : hotel.getBookings()) {
            System.out.println("  " + b);
        }
    }
}