package com.payflow.payflow_api.entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    @Column(nullable = false)
    private String name;



    @NotBlank(message = "UPI ID cannot be empty")
    @Column(nullable = false, unique = true)
    private String upi_id;

    private Double balance;

    @NotNull(message = "Phone number cannot be null")
    private String phone_number;



    public User(Long id, String name, String upi_id, Double balance, String phone_number) {
        this.id = id;
        this.name = name;
        this.upi_id = upi_id;
        this.balance = balance;
        this.phone_number = phone_number;
    }


    public  User (){

    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUpi_id() {
        return upi_id;
    }

    public void setUpi_id(String upi_id) {
        this.upi_id = upi_id;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    public String getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(String phone_number) {
        this.phone_number = phone_number;
    }
}
