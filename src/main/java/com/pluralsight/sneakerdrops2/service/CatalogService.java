package com.example.sneakerdrops2.service;

import com.example.sneakerdrops2.models.Catalog;
import com.example.sneakerdrops2.models.Sneaker;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CatalogService {

    private final SneakerService sneakerService;
    private final BrandService brandService;

    // Constructor
    public CatalogService(SneakerService sneakerService,
                          BrandService brandService) {

        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }

    // Retrieve all sneakers
    public List<Sneaker> getAllSneakers() {
        return sneakerService.getAllSneakers();
    }

    // Retrieve sneaker by ID
    public Sneaker getSneakerById(int sneakerId) {

        for (Sneaker sneaker : getAllSneakers()) {

            if (sneaker.getSneakerId() == sneakerId) {
                return sneaker;
            }
        }

        return null;
    }

    // Retrieve complete catalog
    public Catalog getCatalog() {

        return new Catalog(
                sneakerService.getAllSneakers(),
                brandService.getAllBrands()
        );
    }
}