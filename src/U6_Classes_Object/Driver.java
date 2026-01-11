package U6_Classes_Object;

public class Driver {
     /*  Car myCar   // This is called Declaration     :: here we are declaring variable of Car Class which is called Reference;
    Car myCar = new Car();

     new Car();   //This is called Initialisation     :: new ke sath jo ye banaya hai vo object . uska address upar bane Reference main dal dere hai ;
     new Keyword se dynamic memory allocation hota hai .
      // jisse run time par hi memory allocate hogi na ki compile time pr ;


   Syntax of Object Creation
     ClassName  ObjectName/ReferneceName = newKeyword Constructor
    accessing object methods and variables using . dot operator
     myCar.drive();
*/
    static int minimumAgeOfDriving =18;
    String name;
    int age;
    String DateOfLicence;
    public  boolean isAllowedDrive(){
        return this.age >= minimumAgeOfDriving;
    }
    static void main() {
//        Car myCar = new Car();
//            currentFuelInLiters--;uel(6);
//        myCar.drive();
//        myCar.drive();
//        myCar.drive();
//        myCar.Add_fuel(3);
//        myCar.drive();
//        System.out.println(myCar.getCurrentFuelLiters());




   Car swift =new Car("Red");
   Car thar = new Car();
//   swift.Add_fuel(6);
   Car startedCar= swift.start();;
   startedCar.drive();;
        System.out.println(swift.color);
// swift.start().drive();   method chaining ;

//        Driver mydrive = new Driver();
//        mydrive.DateOfLicence = "1/Jan/2024";
//        // Non-static field 'DateOfLicence' cannot be referenced from a static context
//        System.out.println(minimumAgeOfDriving);
//  // main method which is static can access static variable here directly;
//
//
//





    }
}
