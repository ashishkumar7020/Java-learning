package U8_Encapsulation_Inheritance.Encapsule;

public class Getter_Setter_Test {

    static void main() {
        Getter_Setter_Car car = new Getter_Setter_Car("Red","Maruti"
                ,4,8000);


        System.out.printf("%s, %s",car.getColor(),car.getModel());

     car.setColor("Red");


    }
}
