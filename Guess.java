import java.util.Random;
import java.util.Scanner;

public class Guess {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner input = new Scanner(System.in);
        int randomnum,Guess,min = 1,max = 100;
        char Yes;

        System.out.println("Welcome to my guessing game");
        
        System.out.print("Would you like to set the range (Y/n): ");
        Yes = input.next().toUpperCase().charAt(0);
        if (Yes == 'Y') {
            System.out.print("Set min: ");
            min = input.nextInt();
            System.out.print("Set max: ");
            max = input.nextInt();
            if (min >= max) {
                System.err.println("Error: Max number cannot be equal to or smaller than min number!");
                System.out.println("Reverting to default max and min");
                min = 1;
                max = 100;
            }
            System.out.printf("Goal: Guess what number I picked between %d and %d\n",min,max);
            randomnum = random.nextInt(min,max+1);
        }else{
            System.out.printf("Goal: Guess what number I picked between %d and %d\n",min,max);
            randomnum = random.nextInt(min,max+1);
        }

        do {
            System.out.print("What number would you like to guess?: ");
            Guess = input.nextInt();

            if (Guess > randomnum) {
                System.out.println("You guessed to high! Try again...");   
            }else if(Guess < randomnum){
                System.out.println("You guessed to low! Try again..."); 
            }else{
                System.out.println("You guessed Right!"); 
            }
        } while (Guess != randomnum);
        input.close();
    }
}
