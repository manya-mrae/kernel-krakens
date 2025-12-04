package com.sleepyhollow;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Booking {
    private static int nextId = 1;
    
    private int id;
    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int numberOfNights;
    private double totalPrice;
    private String status; // PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED
    private LocalDate createdDate;
    
    public Booking(Guest guest, Room room, LocalDate checkInDate, LocalDate checkOutDate) {
        this.id = nextId++;
        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfNights = (int) ChronoUnit.DAYS.between(checkInDate, checkOutDate);
        this.status = "PENDING";
        this.createdDate = LocalDate.now();
        this.totalPrice = 0.0; // Will be calculated
    }
    
    public int getId() {
        return id;
    }
    
    public Guest getGuest() {
        return guest;
    }
    
    public Room getRoom() {
        return room;
    }
    
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    
    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }
    
    public int getNumberOfNights() {
        return numberOfNights;
    }
    
    public double getTotalPrice() {
        return totalPrice;
    }
    
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public LocalDate getCreatedDate() {
        return createdDate;
    }
    
    @Override
    public String toString() {
        return "Booking{" +
                "id=" + id +
                ", guest=" + guest.getName() +
                ", room=" + room.getNumber() +
                ", checkIn=" + checkInDate +
                ", checkOut=" + checkOutDate +
                ", nights=" + numberOfNights +
                ", total=$" + String.format("%.2f", totalPrice) +
                ", status='" + status + '\'' +
                '}';
    }
}