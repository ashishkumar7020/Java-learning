package Challenges;

import java.util.Scanner;

public class Challenge74 {
    int random;
    Challenge74(){
        random = (int)Math.ceil(Math.random()*100);
    }

    /**
     *
     * @param guess the number that player guessed
     * @return  Negative if guessed number is smaller
     * 0 if number is correct
     *   Positive if guessed number is higher
     */

    int  Guess(int guess){
        return guess - random;
    }
    static void main() {
        Scanner  input = new Scanner(System.in);
        Challenge74 game = new Challenge74();

        System.out.println("Welcome to guessing game");
        System.out.println("guess the number between 1 to 100");
        int guess;
        int result;
        do {
            System.out.println("Guess the number :");
            guess = input.nextInt();
            result = game.Guess(guess);
            if ( result == 0){
                System.out.println("congrats your guess is correct ");
            }else if (result <0){
                System.out.println("Please , guess Higher");
            }else {
                System.out.println("please guess lower");
            }
        }while (result != 0);



    }
}
