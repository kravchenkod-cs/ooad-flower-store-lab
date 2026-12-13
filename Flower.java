package ua.edu.ucu.apps.flowerstore.flower;

/** A single flower: sepal length, colour, price and type. */
public class Flower {
    private final FlowerType flowerType;
    private double sepalLength;
    private FlowerColor color = FlowerColor.RED;
    private double price;

    public Flower() {
        this(FlowerType.ROSE);
    }

    public Flower(FlowerType flowerType) {
        this.flowerType = flowerType;
    }

    /** Copy constructor. */
    public Flower(Flower other) {
        this.flowerType = other.flowerType;
        this.sepalLength = other.sepalLength;
        this.color = other.color;
        this.price = other.price;
    }

    public double getSepalLength() {
        return sepalLength;
    }

    public void setSepalLength(double sepalLength) {
        if (sepalLength < 0) {
            throw new IllegalArgumentException("sepal length must not be negative");
        }
        this.sepalLength = sepalLength;
    }

    public String getColor() {
        return color.toString();
    }

    public void setColor(FlowerColor color) {
        if (color == null) {
            throw new IllegalArgumentException("color must not be null");
        }
        this.color = color;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("price must not be negative");
        }
        this.price = price;
    }

    public FlowerType getFlowerType() {
        return flowerType;
    }
}
