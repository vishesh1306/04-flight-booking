package com.flight.service;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    /**
     * Simulates processing a payment through a gateway (e.g., Stripe, PayPal, Razorpay).
     * * @param amount The total booking fare to charge.
     * @param paymentMethod The mode of payment (e.g., "CREDIT_CARD", "UPI").
     * @return true if payment is successful, false if it fails.
     */
    public boolean processPayment(Double amount, String paymentMethod) {
        // 1. Validation check: If no amount is provided or it's free/negative, fail the transaction.
        if (amount == null || amount <= 0) {
            return false;
        }

        // 2. Business Logic Simulation:
        // You can simulate a payment failure by passing a specific method, like "INVALID_CARD".
        if ("INVALID_CARD".equalsIgnoreCase(paymentMethod) || "FAIL".equalsIgnoreCase(paymentMethod)) {
            return false; 
        }

        // 3. In a real-world project, this is where you would place your HTTP client call
        // (e.g., using RestTemplate or WebClient) to connect to a payment gateway provider API.
        
        return true; // Payment approved successfully
    }
}
