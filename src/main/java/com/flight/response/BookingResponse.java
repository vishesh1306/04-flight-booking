package com.flight.response;

public class BookingResponse {

    private boolean success;
    private String message;
    private String bookingId;
    private String pnrNumber;
    private String status;

    public BookingResponse() {}

    public BookingResponse(boolean success, String message, String bookingId, String pnrNumber, String status) {
        this.success = success;
        this.message = message;
        this.bookingId = bookingId;
        this.pnrNumber = pnrNumber;
        this.status = status;
    }

    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getBookingId() { return bookingId; }
    public void setBookingId(String bookingId) { this.bookingId = bookingId; }

    public String getPnrNumber() { return pnrNumber; }
    public void setPnrNumber(String pnrNumber) { this.pnrNumber = pnrNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}