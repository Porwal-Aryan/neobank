package com.aryan.neobank.dto.request;

public class PaymentRequest {
    private String sender;
    private String receiver;
    private Double amount;
    public String getSender() {
        return sender;
    }
    public void setSender(String sender) {
        this.sender = sender;
    }
    public String getReceiver() {
        return receiver;
    }
    public void setReceiver(String receiver){
        this.receiver = receiver;
    }
    public Double getAmount(){
        return amount;
    }
    public void setAmount(Double amount){
        this.amount = amount;
    }
}
