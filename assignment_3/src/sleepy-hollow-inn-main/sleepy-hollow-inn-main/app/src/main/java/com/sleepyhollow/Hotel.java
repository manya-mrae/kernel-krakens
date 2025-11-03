package com.sleepyhollow;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

public class Hotel {
    private String name;
    private List<Room> rooms;
    private List<Booking> bookings;
    
    public Hotel(String name) {
        this.name = name;
        this.rooms = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    
    public String getName() {
        return name;
    }
    
    public void addRoom(Room room) {
        rooms.add(room);
    }
    
    public List<Room> getRooms() {
        return rooms;
    }
    
    public List<Booking> getBookings() {
        return bookings;
    }
    
    /**
     * Creates a new booking.
     */
    public Booking createBooking(Guest guest, Room room, LocalDate checkIn, LocalDate checkOut) {
        // Validate dates
        if (checkIn.isAfter(checkOut) || checkIn.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Invalid dates");
        }
        
        // Check availability
        if (!isRoomAvailable(room, checkIn, checkOut)) {
            throw new IllegalStateException("Room not available for these dates");
        }
        
        Booking booking = new Booking(guest, room, checkIn, checkOut);
        
        double price = calculatePrice(booking);
        booking.setTotalPrice(price);
        
        bookings.add(booking);
        guest.addBooking(booking);
        
        sendEmailToGuest(guest, "Booking created! ID: " + booking.getId());
        System.out.println("[FRONT DESK] New booking created: " + booking.getId());
        
        return booking;
    }
    
    /**
     * Confirms a booking.
     */
    public void confirmBooking(Booking booking) {
        if (booking.getStatus().equals("PENDING")) {
            booking.setStatus("CONFIRMED");
            
            sendEmailToGuest(booking.getGuest(), "Booking confirmed! Total: $" + booking.getTotalPrice());
            notifyHousekeeping("Prepare room " + booking.getRoom().getNumber() + " for " + booking.getCheckInDate());
            notifyFrontDesk("Booking " + booking.getId() + " confirmed");
            notifyAccounting("Deposit received for booking " + booking.getId());
            
        } else if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalStateException("Cannot confirm a cancelled booking");
        } else if (booking.getStatus().equals("CONFIRMED")) {
            throw new IllegalStateException("Booking already confirmed");
        } else if (booking.getStatus().equals("CHECKED_IN")) {
            throw new IllegalStateException("Booking already checked in");
        } else if (booking.getStatus().equals("CHECKED_OUT")) {
            throw new IllegalStateException("Booking already completed");
        }
    }
    
    /**
     * Checks in a guest.
     */
    public void checkIn(Booking booking) {
        if (booking.getStatus().equals("CONFIRMED")) {
            if (!booking.getCheckInDate().equals(LocalDate.now())) {
                System.out.println("Warning: Checking in on different date than reserved");
            }
            booking.setStatus("CHECKED_IN");
            
            sendEmailToGuest(booking.getGuest(), "Welcome to Sleepy Hollow Inn!");
            notifyHousekeeping("Room " + booking.getRoom().getNumber() + " occupied");
            notifyFrontDesk("Guest " + booking.getGuest().getName() + " checked in");
            
        } else if (booking.getStatus().equals("PENDING")) {
            throw new IllegalStateException("Cannot check in - booking not confirmed");
        } else if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalStateException("Cannot check in - booking cancelled");
        } else if (booking.getStatus().equals("CHECKED_IN")) {
            throw new IllegalStateException("Already checked in");
        } else if (booking.getStatus().equals("CHECKED_OUT")) {
            throw new IllegalStateException("Booking already completed");
        }
    }
    
    /**
     * Checks out a guest.
     */
    public void checkOut(Booking booking) {
        if (booking.getStatus().equals("CHECKED_IN")) {
            booking.setStatus("CHECKED_OUT");
            
            sendEmailToGuest(booking.getGuest(), "Thank you for staying at Sleepy Hollow Inn!");
            notifyHousekeeping("Clean room " + booking.getRoom().getNumber());
            notifyFrontDesk("Guest " + booking.getGuest().getName() + " checked out");
            notifyAccounting("Final payment received for booking " + booking.getId());
            
        } else if (booking.getStatus().equals("PENDING")) {
            throw new IllegalStateException("Cannot check out - not checked in");
        } else if (booking.getStatus().equals("CONFIRMED")) {
            throw new IllegalStateException("Cannot check out - guest hasn't checked in");
        } else if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalStateException("Cannot check out - booking cancelled");
        } else if (booking.getStatus().equals("CHECKED_OUT")) {
            throw new IllegalStateException("Already checked out");
        }
    }
    
    /**
     * Cancels a booking.
     */
    public double cancelBooking(Booking booking) {
        double refundAmount = 0.0;
        
        if (booking.getStatus().equals("PENDING")) {
            booking.setStatus("CANCELLED");
            // No refund for pending bookings
            refundAmount = 0.0;
            
            sendEmailToGuest(booking.getGuest(), "Booking cancelled. No charges.");
            notifyFrontDesk("Booking " + booking.getId() + " cancelled (was pending)");
            
        } else if (booking.getStatus().equals("CONFIRMED")) {
            long daysUntilCheckIn = ChronoUnit.DAYS.between(LocalDate.now(), booking.getCheckInDate());
            String policy = booking.getRoom().getCancellationPolicy();
            
            if (policy.equals("FLEXIBLE")) {
                if (daysUntilCheckIn >= 1) {
                    refundAmount = booking.getTotalPrice();
                } else {
                    refundAmount = 0.0;
                }
            } else if (policy.equals("MODERATE")) {
                if (daysUntilCheckIn >= 7) {
                    refundAmount = booking.getTotalPrice();
                } else if (daysUntilCheckIn >= 3) {
                    refundAmount = booking.getTotalPrice() * 0.5;
                } else {
                    refundAmount = 0.0;
                }
            } else if (policy.equals("STRICT")) {
                if (daysUntilCheckIn >= 14) {
                    refundAmount = booking.getTotalPrice() * 0.5;
                } else {
                    refundAmount = 0.0;
                }
            }
            
            booking.setStatus("CANCELLED");
            
            sendEmailToGuest(booking.getGuest(), "Booking cancelled. Refund: $" + refundAmount);
            notifyHousekeeping("Cancel preparation for room " + booking.getRoom().getNumber());
            notifyFrontDesk("Booking " + booking.getId() + " cancelled");
            notifyAccounting("Process refund: $" + refundAmount + " for booking " + booking.getId());
            
        } else if (booking.getStatus().equals("CHECKED_IN")) {
            throw new IllegalStateException("Cannot cancel - guest is currently checked in");
        } else if (booking.getStatus().equals("CHECKED_OUT")) {
            throw new IllegalStateException("Cannot cancel - booking already completed");
        } else if (booking.getStatus().equals("CANCELLED")) {
            throw new IllegalStateException("Booking already cancelled");
        }
        
        return refundAmount;
    }
    
    /**
     * Calculates the total price for a booking.
     */
    public double calculatePrice(Booking booking) {
        Room room = booking.getRoom();
        LocalDate checkIn = booking.getCheckInDate();
        int nights = booking.getNumberOfNights();
        Guest guest = booking.getGuest();
        
        // Start with base price
        double price = room.getBasePrice() * nights;
        
        int checkInMonth = checkIn.getMonthValue();
        
        if (checkInMonth >= 6 && checkInMonth <= 8) {
            // High season (June-August): +50%
            price = price * 1.5;
            
            // Apply length of stay discount in high season
            if (nights >= 14) {
                price = price * 0.85; // 15% off
            } else if (nights >= 7) {
                price = price * 0.90; // 10% off
            }
            
        } else if (checkInMonth >= 11 || checkInMonth <= 2) {
            // Low season (Nov-Feb): -20%
            price = price * 0.80;
            
            // Different discounts in low season
            if (nights >= 14) {
                price = price * 0.85;
            } else if (nights >= 7) {
                price = price * 0.90;
            }
            
            // Extra discount for very long stays in low season
            if (nights >= 21) {
                price = price * 0.95; // Additional 5% off
            }
            
        } else {
            // Regular season: base price
            
            // Length of stay discount
            if (nights >= 14) {
                price = price * 0.85;
            } else if (nights >= 7) {
                price = price * 0.90;
            }
        }
        
        String loyaltyLevel = guest.getLoyaltyLevel();
        
        if (loyaltyLevel.equals("GOLD")) {
            price = price * 0.90; // 10% off for gold
        } else if (loyaltyLevel.equals("SILVER")) {
            price = price * 0.95; // 5% off for silver
        } else if (loyaltyLevel.equals("REGULAR")) {
            // No discount
        }
        
        // Round to 2 decimal places
        price = Math.round(price * 100.0) / 100.0;
        
        return price;
    }
    
    /**
     * Checks if a room is available for given dates.
     */
    public boolean isRoomAvailable(Room room, LocalDate checkIn, LocalDate checkOut) {
        for (Booking booking : bookings) {
            if (booking.getRoom().equals(room)) {
                // Skip cancelled bookings
                if (booking.getStatus().equals("CANCELLED")) {
                    continue;
                }
                
                // Check for date overlap
                boolean overlap = !checkOut.isBefore(booking.getCheckInDate()) && 
                                !checkIn.isAfter(booking.getCheckOutDate());
                
                if (overlap) {
                    return false;
                }
            }
        }
        return true;
    }
    
    private void sendEmailToGuest(Guest guest, String message) {
        System.out.println("[EMAIL] To: " + guest.getEmail() + " - " + message);
    }
    
    private void notifyHousekeeping(String message) {
        System.out.println("[HOUSEKEEPING] " + message);
    }
    
    private void notifyFrontDesk(String message) {
        System.out.println("[FRONT DESK] " + message);
    }
    
    private void notifyAccounting(String message) {
        System.out.println("[ACCOUNTING] " + message);
    }
    
    /**
     * Get all bookings for a specific guest.
     */
    public List<Booking> getBookingsForGuest(Guest guest) {
        List<Booking> guestBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getGuest().equals(guest)) {
                guestBookings.add(booking);
            }
        }
        return guestBookings;
    }
    
    /**
     * Get all active (non-cancelled) bookings.
     */
    public List<Booking> getActiveBookings() {
        List<Booking> active = new ArrayList<>();
        for (Booking booking : bookings) {
            if (!booking.getStatus().equals("CANCELLED")) {
                active.add(booking);
            }
        }
        return active;
    }
}