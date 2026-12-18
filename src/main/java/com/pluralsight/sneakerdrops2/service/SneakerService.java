package com.example.sneakerdrops2.service;

import com.example.sneakerdrops2.models.Sneaker;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class SneakerService {

    private final List<Sneaker> sneakers = new ArrayList<>();

    // Constructor
    public SneakerService() {
    }

    // Retrieve all sneakers
    public List<Sneaker> getAllSneakers() {
        return sneakers;
    }

    // Retrieve sneaker by ID
    public Sneaker getSneakerById(int sneakerId) {

        for (Sneaker sneaker : sneakers) {

            if (sneaker.getSneakerId() == sneakerId) {
                return sneaker;
            }
        }

        return null;
    }

    // Add a new sneaker
    public void addSneaker(Sneaker sneaker) {
        sneakers.add(sneaker);
    }

    // Delete sneaker by ID
    public void deleteSneaker(int sneakerId) {

        sneakers.removeIf(
                sneaker -> sneaker.getSneakerId() == sneakerId
        );
    }
}
