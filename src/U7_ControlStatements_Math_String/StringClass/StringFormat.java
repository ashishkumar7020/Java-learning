package U7_ControlStatements_Math_String.StringClass;

public class StringFormat {
    static void main() {

        int marks=45;
        String name = "Ashish Kumar";
        System.out.println("Hello, your name is "+name+" and your marks are:  "+marks);


         // String  new  format :


        System.out.printf(" Hello , your name is %-15S and your marks are : %d\n\n",name,marks);



        int number = 123457890;
        System.out.printf("%d\n",number);
        System.out.printf("%15d\n",number);
        System.out.printf("%,15d\n",number);
        System.out.printf("%+,15d\n",number);
        System.out.printf("%+-,15d\n",number);
    }
}
