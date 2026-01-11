package Challenges;

public class Challenge89 {

    static void main() {
        System.out.println(concat("Ashish","Kumar"));
    }

   public static String concat(String... ars){
        StringBuilder str = new StringBuilder();

       for(String s : ars){
           str.append(s).append(" ");
       }
       return str.toString();
    }


}
