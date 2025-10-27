package ucu.edu.ua.flowerstore;

public class Chamomile extends Flower {
    public Chamomile() {
        setType(FlowerType.CHAMOMILE);
    }

    public Chamomile(double sepalLength, double price, FlowerColor color) {
        super(sepalLength, color, price, FlowerType.CHAMOMILE);
    }
}