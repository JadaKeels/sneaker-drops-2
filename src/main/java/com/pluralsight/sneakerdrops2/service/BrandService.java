package com.example.sneakerdrops2.service;

import com.example.sneakerdrops2.models.Brand;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BrandService {

    private final List<Brand> brands = new ArrayList<>();

    // Constructor
    public BrandService() {
    }

    // Retrieve all brands
    public List<Brand> getAllBrands() {
        return brands;
    }

    // Retrieve brand by ID
    public Brand getBrandById(int brandId) {

        for (Brand brand : brands) {

            if (brand.getBrandId() == brandId) {
                return brand;
            }
        }

        return null;
    }

    // Add a new brand
    public void addBrand(Brand brand) {
        brands.add(brand);
    }

    // Delete a brand by ID
    public void deleteBrand(int brandId) {

        brands.removeIf(
                brand -> brand.getBrandId() == brandId
        );
    }
}