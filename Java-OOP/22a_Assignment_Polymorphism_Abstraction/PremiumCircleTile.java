public class PremiumCircleTile extends  CircleTile{
    // protected double radius;
    static final double PI = 3.14;

    PremiumCircleTile(String code, double radius) {
        super(code, radius);
        System.out.println("CircleTile PI : (print it... hare)");
    }

    // @Override
    // double area() {
    //     return this.radius * this.radius * PI;
    // }

    // public double circumference() {
    //     return this.radius * PI;
    // }

}
