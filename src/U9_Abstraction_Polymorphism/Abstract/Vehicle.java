package U9_Abstraction_Polymorphism.Abstract;

public abstract class Vehicle implements Transport
{

    private int noOfTires;

    @Override
    public void getSetGo() {
        System.out.println("Lets Go");
    }

    public abstract void makeStartSound();

    public Vehicle(int noOfTires) {
        this.noOfTires = noOfTires;
    }

    public int getNoOfTires() {
        return noOfTires;
    }

    public void setNoOfTires(int noOfTires) {
        this.noOfTires = noOfTires;
    }

    public void commute(){
        this.noOfTires=noOfTires;
    }
}
