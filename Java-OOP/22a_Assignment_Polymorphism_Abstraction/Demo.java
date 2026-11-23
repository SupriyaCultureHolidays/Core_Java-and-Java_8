public class Demo {
    public static void main(String[] args){
        Tile[] cart = {
            new SquareTile("SQ1", 4),
            new RectangleTile("RC1", 6, 4),
            new CircleTile("CR1", 5),
            new PremiumCircleTile("PC1", 5)
        };

        for (Tile tile : cart) {
            System.out.println(tile);
        }
        
    }
}
