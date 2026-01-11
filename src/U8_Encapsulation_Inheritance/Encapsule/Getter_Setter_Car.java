package U8_Encapsulation_Inheritance.Encapsule;

public class Getter_Setter_Car {


    private String color; // public
    private String model;   // public
    private double fuelLevel;
    private long costOfPurchase;    // default

    public Getter_Setter_Car(String color, String model, double fuelLevel, long costOfPurchase) {
        this.color = color;
        this.model = model;
        this.fuelLevel = fuelLevel;
        this.costOfPurchase = costOfPurchase;
    }


    public  String getColor(){
        return color;
    }
    public String getModel(){
        return model;
    }

    public void setColor(String color){
        this.color= color;
    }

    public void setModel(String model){
        this.model=model;
    }

    public long getCostOfPurchase() {
        return costOfPurchase;
    }

    public void setCostOfPurchase(long costOfPurchase) {
        this.costOfPurchase = costOfPurchase;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    public void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }
}
