package com.flight.controller;

import com.flight.request.BookingRequest;
import com.flight.response.BookingResponse;
import com.flight.service.BookingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<BookingResponse> bookFlight(@RequestBody BookingRequest request) {
        try {
            // If payment succeeds, it returns the normal 201 Created response
            BookingResponse response = bookingService.createBooking(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
            
        } catch (RuntimeException e) {
            // If payment fails, this catches the exception and returns a clean error message
            BookingResponse errorResponse = new BookingResponse();
            errorResponse.setSuccess(false);
            errorResponse.setMessage(e.getMessage()); // Displays: "Payment failed! Entire booking..."
            errorResponse.setStatus("FAILED");
            
            return new ResponseEntity<>(errorResponse, HttpStatus.PAYMENT_REQUIRED);
        }
    }

    @GetMapping("/pnr/{pnrNumber}")
    public ResponseEntity<BookingResponse> getPnrStatus(@PathVariable String pnrNumber) {
        BookingResponse response = bookingService.checkPnrStatus(pnrNumber);
        if (!response.isSuccess()) {
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}