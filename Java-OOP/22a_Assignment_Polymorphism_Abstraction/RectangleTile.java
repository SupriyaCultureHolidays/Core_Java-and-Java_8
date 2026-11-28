// ===== Task 2: Subclass =====
public class RectangleTile extends Tile {
    protected double length;
    protected double width;

    RectangleTile(String code, double length, double width) {
        super(code);
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }

    // toString() ekhane lagbe na - Tile-er toString() use hobe.
}
