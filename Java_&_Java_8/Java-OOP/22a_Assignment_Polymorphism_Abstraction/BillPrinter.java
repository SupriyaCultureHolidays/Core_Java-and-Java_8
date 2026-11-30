// ===== Task 7: Compile-time Polymorphism (Method Overloading) =====
// Ek-i nam "print", kintu parameter alada.
// Kon print() call hobe seta compiler argument dekhe COMPILE TIME-e thik kore fele.
public class BillPrinter {

    // 1) ekta tile
    void print(Tile t) {
        System.out.println(t + " -> " + Tile.round(t.price()));
    }

    // 2) onek tile (array) - shob print kore total dekhay
    void print(Tile[] tiles) {
        double total = 0;
        for (Tile t : tiles) {
            print(t); // overloaded print(Tile) call
            total += t.price();
        }
        System.out.println("Cart Total: " + Tile.round(total));
    }

    // 3) ekta tile, koyekta piece
    void print(Tile t, int qty) {
        System.out.println(t + " x " + qty + " = " + Tile.round(t.price() * qty));
    }
}
