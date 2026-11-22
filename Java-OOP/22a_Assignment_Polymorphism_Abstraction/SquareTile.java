public class SquareTile extends  Tile{
    protected  double side;
    SquareTile(String code, double side){
        super(code);
        this.side = side;
    }
    @Override 
    double area(){
        return this.side * this.side;
    }
}
