package com.example.sneakerdrops2.service;

import com.example.sneakerdrops2.models.Catalog;
import org.springframework.stereotype.Service;

@Service
public class CatalogService {
    private final SneakerService sneakerService;
    private final BrandService brandService;
    public CatalogService(
            SneakerService sneakerService,
            BrandService brandService) {
        this.sneakerService = sneakerService;
        this.brandService = brandService;
    }
    public Catalog getCatalog() {
        return new Catalog(
                sneakerService.getAll(),
                brandService.getAll()
        );
    }
}