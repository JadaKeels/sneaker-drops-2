package com.example.sneakerdrops2.service;

import com.example.sneakerdrops2.models.Sneaker;

import org.springframework.stereotype.Service;

import java.util.ArrayList;

import java.util.List;

@Service

public class SneakerService {

    private final List<Sneaker> sneakers;

    public SneakerService() {

        sneakers = new ArrayList<>();

        sneakers.add(new Sneaker(

                1, "Air Jordan 1", "Jordan"

        ));

        sneakers.add(new Sneaker(

                2, "Air Force 1", "Nike"

        ));

        sneakers.add(new Sneaker(

                3, "Yeezy Boost 350", "Adidas"

        ));

        sneakers.add(new Sneaker(

                4, "550", "New Balance"

        ));

        sneakers.add(new Sneaker(

                5, "Dunk Low", "Nike"

        ));

    }

    public List<Sneaker> getAll() {

        return sneakers;

    }

}
