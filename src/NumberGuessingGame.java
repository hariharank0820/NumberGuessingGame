import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numberToGuess = random.nextInt(100) + 1;
        int userGuess = 0;
        int attempts = 0;

        System.out.println("Welcome To Number Guessing Game!");
        System.out.println("I Have Selected Number Between 1-100");
        System.out.println("Try To Guess The Number");

        while(userGuess != numberToGuess){
            System.out.print("\n Enter your guess: ");
            userGuess = sc.nextInt();
            attempts++;
            if(userGuess < numberToGuess){
                System.out.println("Too Low! Try again.");
            } else if (userGuess > numberToGuess) {
                System.out.println("To High! Try again.");
            }else{
                System.out.println("Congratulation! You guessed the correct in " + attempts + " attempts.");
            }
        }
        sc.close();
    }
}
