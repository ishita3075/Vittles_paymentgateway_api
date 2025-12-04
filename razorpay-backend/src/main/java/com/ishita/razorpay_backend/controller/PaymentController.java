package com.ishita.razorpay_backend.controller;

import com.ishita.razorpay_backend.dto.CreateOrderRequest;
import com.ishita.razorpay_backend.dto.CreateOrderResponse;
import com.ishita.razorpay_backend.service.PaymentService;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    @Value("${razorpay.key_id}")
    private String razorpayKeyId;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest request) {
        try {
            if (request.getCurrency() == null || request.getCurrency().isEmpty()) {
                request.setCurrency("INR");
            }
            if (request.getReceipt() == null || request.getReceipt().isEmpty()) {
                request.setReceipt("rcpt_" + System.currentTimeMillis());
            }

            // Call our service -> talks to Razorpay HTTPS API
            JSONObject order = paymentService.createRazorpayOrder(
                    request.getAmount(),
                    request.getCurrency(),
                    request.getReceipt()
            );

            // Map Razorpay JSON to our response DTO
            CreateOrderResponse response = new CreateOrderResponse(
                    order.getString("id"),
                    order.getString("currency"),
                    order.getInt("amount"),
                    razorpayKeyId
            );

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity
                    .status(500)
                    .body("Error creating Razorpay order: " + e.getMessage());
        }
    }
}
