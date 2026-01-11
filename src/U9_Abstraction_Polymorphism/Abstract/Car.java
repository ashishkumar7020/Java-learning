package U9_Abstraction_Polymorphism.Abstract;



public class Car extends Vehicle{

    private int noOfDoors;


    @Override
    public void makeStartSound() {
        System.out.println("Done.........");
    }

    public Car(int noOfTires) {
        super(noOfTires);
    }





}
