public class CircleTile extends Tile {
    protected double radius;
    static final double PI = 3.14;

    CircleTile(String code, double radius) {
        super(code);
        this.radius = radius;
    }

    @Override
    double area() {
        return this.radius * this.radius * PI;
    }

    public double circumference() {
        return this.radius * PI;
    }

    public final double printBill() {
        return area() * 1.5;
    }

    @Override
    public String toString() {
        return getClass().getName();
    }
}
