package ucu.edu.ua.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ucu.edu.ua.flowerstore.Chamomile;
import ucu.edu.ua.flowerstore.Flower;
import ucu.edu.ua.flowerstore.FlowerColor;
import ucu.edu.ua.flowerstore.Rose;
import ucu.edu.ua.flowerstore.Tulip;

@RestController
@RequestMapping("/api/flowers")
public class FlowerController {

    @GetMapping
    public List<Flower> getFlowers() {
        return List.of(
                new Rose(10.0, 25.0, FlowerColor.RED),
                new Tulip(8.0, 15.0, FlowerColor.WHITE),
                new Chamomile(6.0, 10.0, FlowerColor.WHITE)
        );
    }

    @GetMapping("/roses")
    public List<Flower> getRoses() {
        return List.of(
                new Rose(10.0, 25.0, FlowerColor.RED),
                new Rose(12.0, 30.0, FlowerColor.RED)
        );
    }

    @GetMapping("/tulips")
    public List<Flower> getTulips() {
        return List.of(
                new Tulip(8.0, 15.0, FlowerColor.WHITE),
                new Tulip(9.0, 18.0, FlowerColor.RED)
        );
    }

    @GetMapping("/chamomiles")
    public List<Flower> getChamomiles() {
        return List.of(
                new Chamomile(6.0, 10.0, FlowerColor.WHITE),
                new Chamomile(7.0, 12.0, FlowerColor.WHITE)
        );
    }
}