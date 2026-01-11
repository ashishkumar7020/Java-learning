package U8_Encapsulation_Inheritance.Encapsule;

public class Access_test {

    static void main() {
        Car car =new Car();
        car.color = "Red";
        car.model = "Swift";
       // car.fuelLevel = " ";
        car.costOfPurchase = 400;
        System.out.println(car);


        Car newCar = new Car("Black", "BMW"
                ,1,50000);

        System.out.println(newCar);


        Default def = new Default();
    }

}
