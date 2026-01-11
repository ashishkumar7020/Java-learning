package U9_Abstraction_Polymorphism.Poly.Overriding;


class  Car extends Vehicle {
    public int noOfDoors() {
        return 4;
    }



    Car(int noOfTires) {
        super(noOfTires);
    }


    @Override
    public void start() {
        super.getNoOfTires();
        System.out.println("Car is starting :" );
    }


}