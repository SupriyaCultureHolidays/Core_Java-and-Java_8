public class RectangleTile extends  Tile{
    protected  double length;
    protected  double width ;

    RectangleTile(String code, double length, double width){
        super(code);
        this.length=length;
        this.width=width;
    }

    @Override 
    double area(){
        return this.length * this.width;
    }

     @Override
    public String toString() {
        return getClass().getName();
    }
    
}
