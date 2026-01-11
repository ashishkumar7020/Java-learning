package Challenges.Challenge83;

import java.util.concurrent.Callable;

public class TestShape {
    static void main() {

       // Shape shape = new Shape();

       Circle circle = new Circle(5);
       Square square = new Square(10.3);


        System.out.printf("The Area of Circle is %5.2f\n",circle.calculateArea());
        System.out.printf("The Area of Square is %5.2f\n",square.calculateArea());



    }

}
