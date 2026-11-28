// ===== Task 2: Subclass =====
public class CircleTile extends Tile {
    protected double radius;

    CircleTile(String code, double radius) {
        super(code);
        this.radius = radius;
    }

    // Math.PI use korchi (3.14159...). 3.14 dile area 78.5 ashe, expected 78.54.
    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    // Extra method - shudhu CircleTile-e ache, Tile-e nei.
    // Tai Tile reference diye eta call korte hole downcast lagbe (Task 6).
    // Formula: 2 * PI * r
    public double circumference() {
        return 2 * Math.PI * radius;
    }

    // ===== Task 3: final method override-er try =====
    // Niche-r code uncomment korle compile error:
    //   error: printBill() in CircleTile cannot override printBill() in Tile
    //     overridden method is final
    //
    // @Override
    // void printBill() {
    //     System.out.println("Circle bill");
    // }
}
