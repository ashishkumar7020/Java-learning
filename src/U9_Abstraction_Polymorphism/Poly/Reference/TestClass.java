package U9_Abstraction_Polymorphism.Poly.Reference;

public class TestClass {

    static void main() {

        Car car = new Car();
       // Vehicle veh = new Vehicle();
        Plane p = new Plane();
         // castTest(veh);
        castTest(car);
        castTest(p);



        // Vehicle vCar = new Car();

       // Car cVeh =  (Car) new Vehicle();


    }
    private  static void castTest(Vehicle v){
          //Car c = (Car) v ;
       //  ((Car) v).noOfDoors();


        v.start();

    }
}
