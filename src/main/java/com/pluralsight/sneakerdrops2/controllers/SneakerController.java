package com.example.sneakerdrops2.controllers;

import com.example.sneakerdrops2.models.Sneaker;
import com.example.sneakerdrops2.service.SneakerService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sneakers")
public class SneakerController {

    private final SneakerService sneakerService;

    // Constructor
    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    // GET: Retrieve all sneakers
    @GetMapping
    public List<Sneaker> getAllSneakers() {
        return sneakerService.getAllSneakers();
    }

    // GET: Retrieve sneaker by ID
    @GetMapping("/{sneakerId}")
    public ResponseEntity<Sneaker> getSneakerById(
            @PathVariable int sneakerId) {

        Sneaker sneaker = sneakerService.getSneakerById(sneakerId);

        if (sneaker == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(sneaker);
    }

    // POST: Add a new sneaker
    @PostMapping
    public ResponseEntity<Sneaker> addSneaker(
            @RequestBody Sneaker sneaker) {

        sneakerService.addSneaker(sneaker);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(sneaker);
    }

    // DELETE: Remove sneaker by ID
    @DeleteMapping("/{sneakerId}")
    public ResponseEntity<Void> deleteSneaker(
            @PathVariable int sneakerId) {

        Sneaker sneaker = sneakerService.getSneakerById(sneakerId);

        if (sneaker == null) {
            return ResponseEntity.notFound().build();
        }

        sneakerService.deleteSneaker(sneakerId);

        return ResponseEntity.noContent().build();
    }
}
