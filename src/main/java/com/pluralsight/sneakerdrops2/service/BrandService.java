package com.example.sneakerdrops2.service;

import com.example.sneakerdrops2.models.Brand;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class BrandService {
    private final List<Brand> brands;
    public BrandService() {
        brands = new ArrayList<>();
        brands.add(new Brand(1, "Nike"));
        brands.add(new Brand(2, "Adidas"));
        brands.add(new Brand(3, "Jordan"));
        brands.add(new Brand(4, "New Balance"));
    }
    public List<Brand> getAll() {
        return brands;
    }
}