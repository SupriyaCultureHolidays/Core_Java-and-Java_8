abstract class Tile {
    protected String code;
    static final double PRICE_PER_SQ_UNIT = 12.5;

    abstract double area();

    public  Tile(String code) {
        this.code = code;
    }

    double price() {
        return area() * PRICE_PER_SQ_UNIT;
    }

    // final void printBill() {
    //     System.out.println("Tile Code: " + code);
    //     System.out.println("Area: " + area());
    //     System.out.println("Price: " + price());
    // }
    // @Override 
    public boolean equals(Object obj){
        if(this==obj){
            return true;
        }
        return false;
    }

}


