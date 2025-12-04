package com.ishita.razorpay_backend.dto;
public class CreateOrderRequest {

    private Integer amount;  // amount in rupees
    private String currency; // e.g. INR
    private String receipt;  // custom receipt ID

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getReceipt() {
        return receipt;
    }

    public void setReceipt(String receipt) {
        this.receipt = receipt;
    }
}
