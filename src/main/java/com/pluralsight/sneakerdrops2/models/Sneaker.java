package com.pluralsight.sneakerdrops2.models;

import java.math.BigDecimal;

public class Sneaker {

    // Fields
    private int sneakerId;
    private String brand;
    private String model;
    private BigDecimal price;

    // Default Constructor
    public Sneaker() {
    }

    // Parameterized Constructor
    public Sneaker(int sneakerId, String brand,
                   String model, BigDecimal price) {
        this.sneakerId = sneakerId;
        this.brand = brand;
        this.model = model;
        this.price = price;
    }

    // Getters and Setters

    public int getSneakerId() {
        return sneakerId;
    }

    public void setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    // toString Method
    @Override
    public String toString() {
        return "Sneaker{" +
                "sneakerId=" + sneakerId +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", price=" + price +
                '}';
    }
}