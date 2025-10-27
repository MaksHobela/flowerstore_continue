package ucu.edu.ua.flowerstore;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Item {
    private FlowerBucket flowerBucket;

    public Item() {
        this.flowerBucket = new FlowerBucket();
    }

    public Item(FlowerBucket flowerBucket) {
        this.flowerBucket = flowerBucket;
    }

    public String getDescription() {
        return "simple item";
    }

    public double getPrice() {
    if (flowerBucket != null) {
        return flowerBucket.getPrice();
    } else {
        return 0.0;
    }
}
}