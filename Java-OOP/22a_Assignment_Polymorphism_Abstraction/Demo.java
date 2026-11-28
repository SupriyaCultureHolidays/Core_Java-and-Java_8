public class Demo {
    public static void main(String[] args) {

        // ===== Task 5: Upcasting + Dynamic Method Dispatch =====
        // Shob object Tile reference-e rakha hocche -> eta UPCASTING (automatic, cast lage na).
        Tile[] cart = {
            new SquareTile("SQ1", 4),
            new RectangleTile("RC1", 6, 4),
            new CircleTile("CR1", 5),
            new PremiumCircleTile("PC1", 5)
        };

        double total = 0;
        for (Tile tile : cart) {
            // println(tile) -> toString() automatic call hoy
            System.out.println(tile);

            // tile.price() -> reference type Tile, kintu kon class-er price()/area() cholbe
            // seta RUNTIME-e actual object dekhe decide hoy (Dynamic Method Dispatch).
            // Compiler shudhu check kore Tile-e price() ache kina; asol method JVM runtime-e bache ney.
            // Tai PremiumCircleTile-er jonno override kora price() (1.5 gun) cholche.
            total += tile.price();

            // ===== Task 6: Downcasting (safe) =====
            // circumference() Tile-e nei, tai tile.circumference() compile hobe na.
            // instanceof diye age check kore, tarpor downcast.
            // PremiumCircleTile-o CircleTile (IS-A), tai eta-o true hobe.
            if (tile instanceof CircleTile) {
                CircleTile c = (CircleTile) tile; // downcast
                System.out.println("  circumference: " + Tile.round(c.circumference()));
            }
        }
        System.out.println("Total: " + Tile.round(total));

        // ===== equals() vs == =====
        SquareTile sq1 = new SquareTile("SQ1", 4);
        SquareTile sq2 = new SquareTile("SQ2", 4);
        // equals() -> amader override kora logic: same class + same area -> true
        // ==       -> reference compare: duto alada object (alada memory) -> false
        System.out.println("sq1.equals(sq2): " + sq1.equals(sq2) + " | sq1 == sq2: " + (sq1 == sq2));
        // hashCode consistent kina dekhai: equal hole hashCode-o same
        System.out.println("hashCode same? " + (sq1.hashCode() == sq2.hashCode()));

        // ===== Task 6: instanceof chara wrong downcast =====
        // Compile hoy (Tile -> CircleTile cast compiler allow kore),
        // kintu runtime-e object asole SquareTile, tai ClassCastException.
        System.out.println("\n--- Wrong downcast ---");
        try {
            Tile t = new SquareTile("SQ9", 2);
            CircleTile c = (CircleTile) t;
            System.out.println(c.circumference());
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }

        // ===== Task 3: final method + final local variable =====
        System.out.println("\n--- printBill() (final method) ---");
        cart[0].printBill();

        final double discount = 10;
        // discount = 20;
        // Uncomment korle compile error:
        //   error: cannot assign a value to final variable discount
        System.out.println("final discount: " + discount);

        // ===== Task 7: Overloading =====
        System.out.println("\n--- BillPrinter (overloading) ---");
        BillPrinter bp = new BillPrinter();
        bp.print(cart[0]);      // print(Tile)
        bp.print(cart[1], 3);   // print(Tile, int)
        bp.print(cart);         // print(Tile[])
    }
}
