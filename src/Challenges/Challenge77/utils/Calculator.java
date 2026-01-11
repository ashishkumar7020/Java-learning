package Challenges.Challenge77.utils;

import Challenges.Challenge77.geometry.Circle;
import Challenges.Challenge77.geometry.Rectangle;

public class Calculator {
    static void main(String[] args) {
        Circle cir = new Circle(4.7);
        Rectangle rect = new Rectangle(10, 20 );


        double cirArea = Math.PI*Math.pow(cir.radius, 2);

        double recArea = rect.breadth * rect.length;


        System.out.printf("Area of Rectangle and Circle is %f and %f ", recArea , cirArea);

    }
}
