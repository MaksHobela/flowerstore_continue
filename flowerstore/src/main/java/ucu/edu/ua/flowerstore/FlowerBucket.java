package ucu.edu.ua.flowerstore;

import java.util.ArrayList;
import java.util.List;

public class FlowerBucket {
    private final List<FlowerPack> packs = new ArrayList<>();

    public void add(FlowerPack pack) {
        packs.add(pack);
    }

    public double getPrice() {
        double sum = 0.0;
        for (FlowerPack p : packs) {
            sum += p.getPrice();
        }
        return sum;
    }
}