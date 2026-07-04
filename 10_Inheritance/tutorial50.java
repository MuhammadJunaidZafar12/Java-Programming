
//Guess the numbers
import java.util.Random;
import java.util.Scanner;

class Game {
    public int number;
    public int noOfGuesses = 0;
    public int takeUserInput;

    Game() {
        Random rand = new Random();
        this.number = rand.nextInt(100);
    }

    public void setnoOfGuesses(int n) {
        this.noOfGuesses = n;
    }

    public int getnoOfguesses() {
        return noOfGuesses;
    }

    void takeUserInput() {
        System.out.println("Guess the number ");
        Scanner sc = new Scanner(System.in);
        takeUserInput = sc.nextInt();
    }

    boolean isCorrectNumber() {
        noOfGuesses++;
        if (takeUserInput == number) {
            System.out.format("Yes you guessed it right,it was %d\nYou guessed it in %d attampts", number, noOfGuesses);
            return true;
        } else if (takeUserInput < number) {
            System.out.println("Too less...");
        } else if (takeUserInput > number) {
            System.out.println("Too high...");
        }
        return false;
    }

}

public class tutorial50 {
    public static void main(String[] args) {
        /*
         * Create a class game, which allows a user to play
         * "Guess the number" game once . Game should have the
         * following methods:
         * 1. Constructor to genrate the random number
         * 2. takeUserInput() to take a user input of a number
         * 3. isCorrectNumber() to detect whether the number
         * entered by the user is true
         * 4. getter and setter for noofGuesses
         * Use properties such as noOfGuesses(int),etc to get
         * this task done
         */

        boolean b = false;
        Game g = new Game();
        while (!b) {

            g.takeUserInput();
            b = g.isCorrectNumber();
            // System.out.println(b);
        }

    }
}
