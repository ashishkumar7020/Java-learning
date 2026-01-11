package U8_Encapsulation_Inheritance.Inherit;

public class InheritanceTest {

    static void main() {


        Vehicle vehicle = new Vehicle();
        vehicle.commute();






        System.out.println(vehicle.toString());
        System.out.println(vehicle.getClass());
        System.out.println(vehicle.hashCode());






        TwoWheeler two = new TwoWheeler();
        two.commute();
        two.balance();


        MotorCycle cycle = new MotorCycle();
        cycle.start();
        cycle.commute();
        cycle.balance();
    }


}
