package ucu.edu.ua.flowerstore;

public class Rose extends Flower {
    public Rose() {
        setType(FlowerType.ROSE);
    }

    public Rose(double sepalLength, double price, FlowerColor color) {
        super(sepalLength, color, price, FlowerType.ROSE);
    }
}