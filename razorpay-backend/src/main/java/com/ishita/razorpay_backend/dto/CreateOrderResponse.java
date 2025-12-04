package com.ishita.razorpay_backend.dto;

public class CreateOrderResponse {

    private String orderId;
    private String currency;
    private Integer amount;       // in paise
    private String razorpayKeyId; // to send to frontend

    public CreateOrderResponse(String orderId, String currency, Integer amount, String razorpayKeyId) {
        this.orderId = orderId;
        this.currency = currency;
        this.amount = amount;
        this.razorpayKeyId = razorpayKeyId;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCurrency() {
        return currency;
    }

    public Integer getAmount() {
        return amount;
    }

    public String getRazorpayKeyId() {
        return razorpayKeyId;
    }
}
