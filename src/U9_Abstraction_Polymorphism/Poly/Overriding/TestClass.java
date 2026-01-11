package U9_Abstraction_Polymorphism.Poly.Overriding;



public class TestClass {

    static void main() {

        Car c = new Car(7);
        Plane p = new Plane();

        // c.start();
       //   p.start();


        castTest(c);
        castTest(p);


    }
    private  static void castTest(Vehicle v){

         v.start();

        /*    Here , v Reference se vahi method call kar sakte hai
        , jo Vehicle ke ho
        but start method object ka call hogaa ..
             jo object banayaa hai........



         */

    }

}
