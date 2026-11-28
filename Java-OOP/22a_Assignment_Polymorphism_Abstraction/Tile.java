import java.util.Objects;

// ===== Task 1: Abstract Class =====
// abstract class-er object banano jay na (new Tile() -> compile error),
// kintu eta subclass-gulor common blueprint.
abstract class Tile {
    protected String code;
    static final double PRICE_PER_SQ_UNIT = 12.5;

    // Abstract method - body nei. Prottek subclass nijer moto area() likhbe.
    abstract double area();

    // Abstract class-er constructor keno lage?
    // -> abstract class-er object direct banano na gele-o, subclass-er object bananor somoy
    //    super(...) diye ei constructor call hoy. Er kaj holo common field (code) initialize kora,
    //    jate prottek subclass-e ek-i code bar bar likhte na hoy.
    public Tile(String code) {
        this.code = code;
    }

    // Concrete method - abstract class-e normal method-o thakte pare.
    // Ekhane area() call hocche, kintu kon class-er area() cholbe seta runtime-e decide hoy
    // (Dynamic Method Dispatch).
    double price() {
        return area() * PRICE_PER_SQ_UNIT;
    }

    // ===== Task 3: final method =====
    // final method subclass override korte pare na.
    // Try korle (CircleTile.java dekho) compile error:
    //   "printBill() in CircleTile cannot override printBill() in Tile; overridden method is final"
    final void printBill() {
        System.out.println("Tile Code: " + code);
        System.out.println("Area: " + round(area()));
        System.out.println("Price: " + round(price()));
    }

    // 2 decimal porjonto round korar helper
    static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    // ===== Task 4: Object class methods =====

    // toString() - System.out.println(tile) korle eta automatic call hoy.
    // getClass().getSimpleName() runtime-e actual class-er nam dey (SquareTile, CircleTile...),
    // tai subclass-e alada kore toString() likhte hoy na.
    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "[code=" + code
                + ", area=" + round(area())
                + ", price=" + round(price()) + "]";
    }

    // equals() - same class ar same area hole equal.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;                                  // ek-i object
        if (obj == null || getClass() != obj.getClass()) return false; // class alada hole false
        Tile other = (Tile) obj;                                       // downcast
        return Double.compare(area(), other.area()) == 0;
    }

    // hashCode() - equals-er sathe consistent hote hobe:
    // dui object equal hole tader hashCode-o same hote hobe.
    // equals class + area use kore, tai hashCode-o class + area diye banano holo.
    @Override
    public int hashCode() {
        return Objects.hash(getClass(), area());
    }
}
