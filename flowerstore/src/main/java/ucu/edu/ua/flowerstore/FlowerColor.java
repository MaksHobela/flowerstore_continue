package ucu.edu.ua.flowerstore;

public enum FlowerColor {
    RED("#FF0000"),
    GREEN("#00FF00"),
    WHITE("#FFFFFF");

    private final String hexColor;

    FlowerColor(String hexColor) {
    this.hexColor = hexColor;
    }

    @Override
    public String toString() {
    return hexColor;
    }
}