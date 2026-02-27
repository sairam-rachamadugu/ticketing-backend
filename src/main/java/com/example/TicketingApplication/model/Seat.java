package com.example.TicketingApplication.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "seats")
public class Seat {

    @Id
    private String id;

    private int seatNumber;
    private boolean booked;
    private String bookedBy;
    private int bookingOrder;

    public Seat() {}

    public Seat(int seatNumber) {
        this.seatNumber = seatNumber;
        this.booked = false;
        this.bookingOrder = 0;
    }

    public String getId() { return id; }
    public int getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return booked; }
    public String getBookedBy() { return bookedBy; }
    public int getBookingOrder() { return bookingOrder; }

    public void setBooked(boolean booked) { this.booked = booked; }
    public void setBookedBy(String bookedBy) { this.bookedBy = bookedBy; }
    public void setBookingOrder(int bookingOrder) { this.bookingOrder = bookingOrder; }
}