package com.example.sneakerdrops2.controllers;

import com.example.sneakerdrops2.models.Sneaker;
import com.example.sneakerdrops2.service.SneakerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/sneakers")
public class SneakerController {
    private final SneakerService sneakerService;
    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }
    @GetMapping
    public List<Sneaker> getAll() {
        return sneakerService.getAll();
    }
}

        sneakers.add(new Sneaker(
                1,
                "Nike",
                "Air Max 90",
                new BigDecimal("130.00")
        ));

        sneakers.add(new Sneaker(
                2,
                "Nike",
                "Air Jordan 1 High",
                new BigDecimal("180.00")
        ));

        sneakers.add(new Sneaker(
                3,
                "Lacoste",
                "Carnaby",
                new BigDecimal("100.00")
        ));

        sneakers.add(new Sneaker(
                4,
                "New Balance",
                "990",
                new BigDecimal("200.00")
        ));

        sneakers.add(new Sneaker(
                5,
                "Fila",
                "Disruptor",
                new BigDecimal("150.00")
        ));

        return sneakers;
    }
}