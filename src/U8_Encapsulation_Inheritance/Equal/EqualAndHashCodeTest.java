package U8_Encapsulation_Inheritance.Equal;

public class EqualAndHashCodeTest {


    static void main(String[] args) {
        Person person1 = new Person(20, 123, "Ashish Kumar");
        Person person2 = new Person(20, 128,"Ashish Kumar");

         if (person2.equals(person1)){
             System.out.println("Equal");
         }else{
             System.out.println("Not Equal");
         }



    }
}
