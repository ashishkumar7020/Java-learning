package Challenges;

public class Challenge73 {
    int roll(){
        double random = Math.random()*6;
        int curr_roll = (int)Math.round(Math.ceil(random));
        return curr_roll;
    }
    static void main() {
     Challenge73 Dice = new Challenge73();
        for(int i=0;i<100;i++){
            System.out.println(Dice.roll());
        }
    }


}
