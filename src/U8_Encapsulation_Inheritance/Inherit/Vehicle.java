package U8_Encapsulation_Inheritance.Inherit;

public class Vehicle {


   protected   int numberOfTires;



    public void setNumberOfTires(int numberOfTires){
     this.numberOfTires=numberOfTires;
    }

    public void commute(){
        System.out.printf("I am going from place A to place Busing %d tires\n",numberOfTires);
    }




}
