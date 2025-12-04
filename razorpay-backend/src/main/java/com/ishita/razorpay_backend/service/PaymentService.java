package com.ishita.razorpay_backend.service;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Service
public class PaymentService {

    @Value("${razorpay.key_id}")
    private String keyId;

    @Value("${razorpay.key_secret}")
    private String keySecret;

    // Simple RestTemplate to call Razorpay HTTP API
    private final RestTemplate restTemplate = new RestTemplate();

    public JSONObject createRazorpayOrder(Integer amountInRupees, String currency, String receipt) throws Exception {

        // Razorpay uses paise
        int amountInPaise = amountInRupees * 100;

        // Build JSON body
        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amountInPaise);
        orderRequest.put("currency", currency);
        orderRequest.put("receipt", receipt);
        orderRequest.put("payment_capture", 1);

        // ---- Basic Auth header: key_id:key_secret (Base64) ----
        String auth = keyId + ":" + keySecret;
        String encodedAuth = Base64.getEncoder()
                .encodeToString(auth.getBytes(StandardCharsets.UTF_8));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", "Basic " + encodedAuth);

        HttpEntity<String> entity = new HttpEntity<>(orderRequest.toString(), headers);

        // Call Razorpay Orders API
        ResponseEntity<String> response = restTemplate.postForEntity(
                "https://api.razorpay.com/v1/orders",
                entity,
                String.class
        );

        // Convert response body to JSONObject and return
        return new JSONObject(response.getBody());
    }
}
