
public class rectangle {
    private double a;
    private double b;
    public rectangle(double a,double b){
        this.a=a;
        this.b=b;
    }
    public double air(){
        return (this.a+this.b)*2;
    }
    public double getWidth(){
        return this.a;
    }
    public double getHeight(){
        return this.b;
    }
    public void setWidth(double w){
        if(w>=0){
        this.a=w;
    }else throw new IllegalArgumentException("Width must be non-negative");
    }
    public void setHeight(double h){
        if(h>=0){
        this.b=h;
    }else throw new IllegalArgumentException("Height must be non-negative");
    }
}
