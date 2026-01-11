package U6_Classes_Object;
  ///  TOPIC :
  /// Instance Variable and Instance Method




public class Car {
      // let this be a class named Car for its attributes and methods ;
      static int noOfCarsSold ;

      int noOfWheels;
      String color;
      float maxSpeed;
      float currentFuelInLiters;
      int noOfSeats;

      Car(String color) {
          this.color = color;
          noOfWheels = 4;
          noOfSeats = 5;
          currentFuelInLiters = 6.0f;
          maxSpeed = 150;
      }
  // static block
      // this is called only once when load  class
       static{
          noOfCarsSold=0;
      System.out.println("I am in static block ");

     }
     // run each time object is created;
      {
          noOfCarsSold++;
          System.out.println("I am in code block");
      }
      Car() {
          this("Black");
          currentFuelInLiters =5;
      }
       /*  Constructor Chaining
       Car(){
         this(color:"Black");
        }
       */
   public Car start(){
       if (currentFuelInLiters == 0){
           System.out.println("Car is out of fuel :");
       }else if (currentFuelInLiters < 5){
           System.out.println("Car is in reserved mode , please refuel");
       }else {
           System.out.println("Car is started , bruhhhhhhhhhh.....");
           currentFuelInLiters--;
       }
       return this;
   }


    public void drive(){
            currentFuelInLiters--;
        System.out.println("Car is Driving");
   }


    public void Add_fuel(float currentFuelInLiters){
        this.currentFuelInLiters += currentFuelInLiters;

        // use of this keyword ;

    }
    public float getCurrentFuelLiters(){
        return currentFuelInLiters;
    }

      static void main() {

      }

}
