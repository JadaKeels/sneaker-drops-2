package com.example.sneakerdrops2.controllers;

import com.example.sneakerdrops2.models.Brand;
import com.example.sneakerdrops2.service.BrandService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/brands")
public class BrandController {
    private final BrandService brandService;
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }
    @GetMapping
    public List<Brand> getAll() {
        return brandService.getAll();
    }
}

        List<Brand> brands = new ArrayList<>();

        brands.add(new Brand(
                1,
                "Nike",
                new Headquarters(
                        1,
                        "Beaverton",
                        "Oregon",
                        "USA"
                )
        ));

        brands.add(new Brand(
                2,
                "Lacoste",
                new Headquarters(
                        2,
                        "Paris",
                        "",
                        "France"
                )
        ));

        brands.add(new Brand(
                3,
                "New Balance",
                new Headquarters(
                        3,
                        "Boston",
                        "Massachusetts",
                        "USA"
                )
        ));

        brands.add(new Brand(
                4,
                "Fila",
                new Headquarters(
                        4,
                        "Seoul",
                        "",
                        "South Korea"
                )
        ));

        return brands;
    }
}
