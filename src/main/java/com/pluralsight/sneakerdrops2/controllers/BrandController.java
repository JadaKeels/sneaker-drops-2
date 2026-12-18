package com.example.sneakerdrops2.controllers;

import com.example.sneakerdrops2.models.Brand;
import com.example.sneakerdrops2.service.BrandService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/brands")
public class BrandController {

    // Field
    private final BrandService brandService;

    // Constructor
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    // GET: Retrieve all brands
    @GetMapping
    public List<Brand> getAll() {
        return brandService.getAllBrands();
    }

    // GET: Retrieve a brand by ID
    @GetMapping("/{id}")
    public ResponseEntity<Brand> getById(@PathVariable int id) {

        Brand brand = brandService.getBrandById(id);

        if (brand == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(brand);
    }
}
