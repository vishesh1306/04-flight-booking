package com.flight.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "flight-bookings")
public class BookingEntity {

    @Id
    @Column(name = "booking_id")
    private String bookingId;
    private String userId;
    private String flightNumber;
    private Double amount;
    private String status;
    private String pnrNumber;

    public BookingEntity() {}

    // Getters and Setters
    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Column(name = "pnr_number")
    public String getPnrNumber() { return pnrNumber; }
    public void setPnrNumber(String pnrNumber) { this.pnrNumber = pnrNumber; }
}
