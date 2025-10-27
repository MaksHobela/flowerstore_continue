package ucu.edu.ua.flowerstore;

public class Tulip extends Flower {
    public Tulip() {
        setType(FlowerType.TULIP);
    }

    public Tulip(double sepalLength, double price, FlowerColor color) {
        super(sepalLength, color, price, FlowerType.TULIP);
    }
}