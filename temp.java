package tp3;
public class temp {
    private double value;
    public temp(double value) {
        if(value < -273.15) {
            throw new IllegalArgumentException("Temperature cannot be below absolute zero.");
        }
        this.value = value;
    }
    public double getValue(){
        return this.value;
    }
    public void setValue(double value){
        if(value < -273.15) {
            throw new IllegalArgumentException("Temperature cannot be below absolute zero.");
        }
        this.value=value;
    }
}
