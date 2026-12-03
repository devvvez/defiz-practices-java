// general project to practice arrays, while loops and user input.

import java.util.Random;
import java.util.Scanner;

public class rockpaperscissors {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        while(playAgain.equals("yes")) {
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().trim().toLowerCase();

            if (!playerChoice.equals("rock") && !playerChoice.equals("scissors") && !playerChoice.equals("paper")) {
                System.out.println("Invalid choice.");
                continue;
            }

            computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer choice : " + computerChoice);


            // 0 - rock 1 - paper 2 - scissors

            if (playerChoice.equals(computerChoice)) {
                System.out.println("It's a tie");
            } else if (playerChoice.equals(choices[0]) && computerChoice.equals(choices[2])) {
                System.out.println("Rock Wins! You win.");
            } else if (playerChoice.equals(choices[0]) && computerChoice.equals(choices[1])) {
                System.out.println("Paper wins! You lose.");
            } else if (playerChoice.equals(choices[2]) && computerChoice.equals(choices[0])) {
                System.out.println("Rock Wins! You lose.");
            } else if (playerChoice.equals(choices[2]) && computerChoice.equals(choices[1])) {
                System.out.println("Scissors win! You win");
            } else if (playerChoice.equals(choices[1]) && computerChoice.equals(choices[0])) {
                System.out.println("Paper wins! You win.");
            } else if (playerChoice.equals(choices[1]) && computerChoice.equals(choices[2])) {
                System.out.println("Scissors lose! You lose.");
            }

            System.out.print("Play again?(yes/no): ");
            playAgain = scanner.nextLine().trim().toLowerCase();

            if (playAgain.equals("yes")){
            }
            else{
                playAgain = "no";
            }
        }
        scanner.close();

        System.out.println("Thanks for playing");
    }
}
