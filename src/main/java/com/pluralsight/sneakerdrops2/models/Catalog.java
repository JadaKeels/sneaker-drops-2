package com.example.sneakerdrops2.models;

import java.util.List;

public class Catalog {

    private List<Sneaker> sneakers;
    private List<Brand> brands;

    // Constructor
    public Catalog(List<Sneaker> sneakers, List<Brand> brands) {
        this.sneakers = sneakers;
        this.brands = brands;
    }

    // Get all sneakers
    public List<Sneaker> getSneakers() {
        return sneakers;
    }

    // Set sneakers
    public void setSneakers(List<Sneaker> sneakers) {
        this.sneakers = sneakers;
    }

    // Get all brands
    public List<Brand> getBrands() {
        return brands;
    }

    // Set brands
    public void setBrands(List<Brand> brands) {
        this.brands = brands;
    }
}