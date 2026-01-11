package Challenges.Challenge82;

public class ArrayOperation {
    
    
    
    private int[] number;

    public ArrayOperation(int[] number) {
        this.number = number;
    }

    public  class Statistics {
        
        
        double mean(){
            double sum =0;
            for (int i : number) {
                sum += i ;
            }
            return sum/(number.length);
        }
//        double median(){
//
//        }
        
    }

}
