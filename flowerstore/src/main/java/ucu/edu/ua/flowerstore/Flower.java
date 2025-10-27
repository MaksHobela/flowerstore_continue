package ucu.edu.ua.flowerstore;

public class Flower {
    private double sepalLength;
    private FlowerColor color;
    private double price;
    private FlowerType type;

    public Flower() {
    }

    public Flower(double sepalLength, FlowerColor color, double price, FlowerType type) {
    this.sepalLength = sepalLength;
    this.color = color;
    this.price = price;
    this.type = type;
    }

    public Flower(Flower other) {
    this(other.sepalLength, other.color, other.price, other.type);
    }

    public double getSepalLength() {
    return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
    this.sepalLength = sepalLength;
    }

    public String getColor() {
    return color.toString();
    }

    public FlowerColor getColorEnum() {
    return color;
    }

    public void setColor(FlowerColor color) {
    this.color = color;
    }

    public double getPrice() {
    return price;
    }

    public void setPrice(double price) {
    this.price = price;
    }

    public FlowerType getType() {
    return type;
    }

    public void setType(FlowerType type) {
    this.type = type;
    }
}