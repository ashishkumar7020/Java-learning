package U4_Operator_ifelse_NumberSystem;

public class if_else {
    static void main() {
        boolean isMale = false;
        String name = "Bob";
        if(isMale){
            System.out.println("Mr."+name);
        }else{
            System.out.println("Ms. "+name);
        }
        System.out.println("Done:");

        boolean isSeniorCitizen = false;
        boolean isAnAdult = true;
        if(isSeniorCitizen){
            System.out.println("Hello Senior Citizen");
        }else {
            if (isAnAdult) {
                System.out.println("Hello Adult");
            } else {
                System.out.println("Hello Child");
            }
        }
        if(isSeniorCitizen){
            System.out.println("Hello Senior Citizen");
        }else if (isAnAdult) {
                System.out.println("Hello Adult");
            } else {
                System.out.println("Hello Child");
            }
        }
    }

