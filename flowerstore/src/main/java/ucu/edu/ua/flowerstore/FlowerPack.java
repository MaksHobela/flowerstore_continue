package ucu.edu.ua.flowerstore;

public class FlowerPack {
    private final Flower flower;
    private final int amount;

    public FlowerPack(Flower flower, int amount) {
        this.flower = flower;
        this.amount = amount;
    }

    public Flower getFlower() {
        return flower;
    }

    public int getAmount() {
        return amount;
    }

    public double getPrice() {
        return amount * flower.getPrice();
    }
}