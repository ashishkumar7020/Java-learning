package U9_Abstraction_Polymorphism.Poly.Method;

public class Overloading {


    public Overloading(){
        System.out.println("Default Constructor called ://");
     }

     public Overloading(String  pop){
         System.out.println(pop);
     }

    public int add(int a , int b){
        return a+b;
    }
   public int add(int a , int b , int c){
        return a+b+c;
   }

   public String add(String a , String b){
        return a+b;
   }

    static void main() {
        Overloading ov = new Overloading();
        System.out.println(ov.add(8,9));

        System.out.println(ov.add(4,8,9));

        System.out.println(ov.add("Ashish ","Kumar"));
    }
}
