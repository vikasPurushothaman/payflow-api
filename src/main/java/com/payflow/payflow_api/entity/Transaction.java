package com.payflow.payflow_api.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

@Entity
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long transcation_id;

    @NotNull
    @NotEmpty
    private String sender_upi_id;

    @NotNull
    @NotEmpty
    private String receiver_upi_id;

    @NotNull(message = "Amount cannot be null")
    @Positive(message = "Amount must be greater than 0")
    private Double amount;

    private String note;


    public Transaction(Long transcation_id, String sender_upi_id, String receiver_upi_id, Double amount, String note) {
        this.transcation_id = transcation_id;
        this.sender_upi_id = sender_upi_id;
        this.receiver_upi_id = receiver_upi_id;
        this.amount = amount;
        this.note = note;
    }

    public Transaction () {

    }


    public Long getTranscation_id() {
        return transcation_id;
    }

    public void setTranscation_id(Long transcation_id) {
        this.transcation_id = transcation_id;
    }

    public String getSender_upi_id() {
        return sender_upi_id;
    }

    public void setSender_upi_id(String sender_upi_id) {
        this.sender_upi_id = sender_upi_id;
    }

    public String getReceiver_upi_id() {
        return receiver_upi_id;
    }

    public void setReceiver_upi_id(String receiver_upi_id) {
        this.receiver_upi_id = receiver_upi_id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
