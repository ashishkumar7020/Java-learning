package Challenges;

import java.util.Scanner;

public class Challenge72 {
    double radiusInMm;

    public Challenge72(double radiusInMm) {
        this.radiusInMm = radiusInMm;
    }

    @Override
    public String toString() {
        return "Circle Properties : Radius in mm is :  "+radiusInMm+"  CircumFerence is :  "+getCircumference()+"Area is : "+getArea();
    }

    double getCircumference(){
        return 2*radiusInMm*Math.PI;
    }

    double getArea(){
        return  Math.PI*Math.pow(radiusInMm,2);
    }

    static void main() {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to the world of Circle:");
        System.out.println("Enter the radius :");
      double radius = input.nextDouble();
      Challenge72 circle = new Challenge72(radius);
        System.out.println(circle);
    }
}
