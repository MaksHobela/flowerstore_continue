package ucu.edu.ua.flowerstore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Store {
    private final List<FlowerPack> inventory = new ArrayList<>();

    public void addToInventory(FlowerPack pack) {
        inventory.add(pack);
    }

    public List<FlowerPack> getInventory() {
        return Collections.unmodifiableList(inventory);
    }

    public List<FlowerPack> search(FlowerType type, FlowerColor color, Double minPrice, Double maxPrice) {
        return inventory.stream().filter(p -> {
            Flower f = p.getFlower();
            boolean ok = true;
            if (type != null) ok &= f.getType() == type;
            if (color != null) ok &= color.toString().equals(f.getColor());
            if (minPrice != null) ok &= f.getPrice() >= minPrice;
            if (maxPrice != null) ok &= f.getPrice() <= maxPrice;
            return ok;
        }).collect(Collectors.toList());
    }
}