package com.flight.service;

import com.flight.request.BookingRequest;
import com.flight.response.BookingResponse;
import com.flight.entity.BookingEntity;
import com.flight.repository.BookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Added for rollback safety

import java.util.Optional;
import java.util.UUID;

@Service
public class BookingService {

	private final BookingRepository bookingRepository;
	private final PaymentService paymentService; // Added PaymentService dependency

    // Updated constructor to inject both repositories and services
    public BookingService(BookingRepository bookingRepository, PaymentService paymentService) {
        this.bookingRepository = bookingRepository;
        this.paymentService = paymentService;
    }

    /**
     * Creates a new flight booking and saves it to MySQL only if payment succeeds.
     */
    @Transactional // Guarantees database rollback if payment fails
    public BookingResponse createBooking(BookingRequest request) {
        
        BookingEntity booking = new BookingEntity();
        
        // Generate real dynamic values
        String generatedBookingId = "BK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        String generatedPnr = UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        
        booking.setBookingId(generatedBookingId);
        booking.setUserId(request.getUserId());
        booking.setFlightNumber(request.getFlightNumber());
        booking.setAmount(request.getAmount());
        booking.setPnrNumber(generatedPnr);
        booking.setStatus("PENDING"); // Set to PENDING initially before payment check

        // 1. Save the entity transiently into the MySQL database
        BookingEntity savedBooking = bookingRepository.save(booking);

        // 2. Delegate the payment processing to the dedicated Payment Service class
        boolean isPaymentSuccessful = paymentService.processPayment(
            request.getAmount(), 
            request.getPaymentMethod() // Assumes your request has getPaymentMethod()
        );

        // 3. Verify payment status
        if (!isPaymentSuccessful) {
            // Throwing a runtime exception forces Spring Data JPA to completely wipe/rollback the saved entity
            throw new RuntimeException("Payment failed! Entire booking transaction rolled back.");
        }

        // 4. If payment passes, finalize confirmation status and save again
        savedBooking.setStatus("CONFIRMED");
        savedBooking = bookingRepository.save(savedBooking);

        // 5. Construct and return response using the data saved in DB
        BookingResponse response = new BookingResponse();
        response.setSuccess(true);
        response.setMessage("Flight ticket booked successfully!");
        response.setBookingId(savedBooking.getBookingId());
        response.setPnrNumber(savedBooking.getPnrNumber()); 
        response.setStatus(savedBooking.getStatus());

        return response;
    }

    /**
     * Retrieves the status of a booking via database lookup.
     */
    public BookingResponse checkPnrStatus(String pnrNumber) {
        if (pnrNumber == null || pnrNumber.trim().isEmpty()) {
            BookingResponse errorResponse = new BookingResponse();
            errorResponse.setSuccess(false);
            errorResponse.setMessage("Invalid PNR number provided.");
            errorResponse.setStatus("UNKNOWN");
            return errorResponse;
        }

        // Look up the booking from MySQL table instead of mocking it
        Optional<BookingEntity> bookingOpt = bookingRepository.findByPnrNumber(pnrNumber);
        
        BookingResponse response = new BookingResponse();
        if (bookingOpt.isPresent()) {
            BookingEntity booking = bookingOpt.get();
            response.setSuccess(true);
            response.setMessage("Booking status retrieved successfully.");
            response.setBookingId(booking.getBookingId());
            response.setPnrNumber(pnrNumber.toUpperCase());
            response.setStatus(booking.getStatus());
        } else {
            response.setSuccess(false);
            response.setMessage("Booking not found for the given reference.");
            response.setStatus("NOT_FOUND");
        }

        return response;
    }
}
