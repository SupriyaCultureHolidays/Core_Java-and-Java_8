// ===== Task 2: Subclass =====
public class SquareTile extends Tile {
    protected double side;

    SquareTile(String code, double side) {
        super(code); // Tile-er constructor call
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }

    // toString() ekhane lagbe na - Tile-er toString() getClass() diye nijei "SquareTile" dekhabe.
}
