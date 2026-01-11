package U7_ControlStatements_Math_String.Statement;

public class breakContinueStatement {


    static void main() {
        int i;
        System.out.println("before loop");
        for( i=1;i<1000 ; i++){
            if(i==101){
                break;
            }
            System.out.println(i);
        }
        System.out.println("Out of loop");
        System.out.println("\n\n");
        int j;
        System.out.println("before loop");
        for(j =1; j <  10; j++){
            if(j ==5){
                continue;
            }
            System.out.println(j);
        }
        System.out.println("Out of loop");


    }


}
