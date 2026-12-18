package com.example.sneakerdrops2.models;

import java.util.List;

public class Catalog {
    private final List<Sneaker> sneakers;
    private final List<Brand> brands;
    public Catalog(List<Sneaker> sneakers,
                   List<Brand> brands) {
        this.sneakers = sneakers;
        this.brands = brands;
    }
    public List<Sneaker> getSneakers() {
        return sneakers;
    }
