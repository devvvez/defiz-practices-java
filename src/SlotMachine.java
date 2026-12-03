// for fun and games

import java.util.Random;
import java.util.Scanner;

public class SlotMachine {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        int balance;

        System.out.print("Enter your balance: ");
        balance = scanner.nextInt();

        int bet;
        int payout;
        String playChoice;
        boolean isPlaying = true;
        String[] row;

        System.out.println("--======================--");
        System.out.println("Welcome to the devvvSlots!");
        System.out.println("--======================--");
        System.out.println("Symbols: # % @ $ &");
        while(balance > 0 && isPlaying){
            System.out.println("--======================--");
            System.out.println("Current balance: $" + balance);
            System.out.print("Place your bet amount. ");
            bet = scanner.nextInt();

            if(bet > balance){
                System.out.println("   INSUFFICIENT FUNDS");
                System.out.println("--======================--");
                continue;
            } else if (bet <= 0) {
                System.out.println("Bet must be greater than 0");
                System.out.println("--======================--");
                continue;
            }
            else{
                balance -= bet;
            }
            System.out.println(balance);

            System.out.println("--======================--");
            System.out.println("       Spinning!");
            System.out.println("--======================--");
            row = spinRow();
            System.out.println("--=======--");
            System.out.println(" " + String.join(" | ", row));
            System.out.println("--=======--");
            payout = getPayout(row, bet);

            if(payout > 0){
                System.out.println("You won! +$" + payout);
                balance += payout;
            }
            else{
                System.out.println("You lost! -$" + bet);
            }

            scanner.nextLine();

            System.out.println("--======================--");
            System.out.print("Play again? [Y/n]: ");
            playChoice = scanner.nextLine().trim().toLowerCase();
            switch (playChoice){
                case "n" -> isPlaying = false;
                default -> {
                    continue;
                }
            }
        }
        scanner.close();

        System.out.println("You exit devvvCasino.");
        System.out.println("Final balance :");
        System.out.println(balance);
    }
    static String[] spinRow(){

        String[] symbols = {"#", "%", "@", "$", "&"};
        String[] row = new String[3];
        Random random = new Random();



        for (int i = 0; i < 3; i++) {
            row[i] = symbols[random.nextInt(symbols.length)];
        }

        return row;
    }

    static int getPayout(String[] row, int bet){

        if(row[0].equals(row[1]) && row.equals(row[2])){
            return switch (row[0]){
                case "#", "%", "@" -> bet * 7;
                case "&" -> bet * 10;
                case "$" -> bet * 50;
                default -> 0;
            };
        }
        else if(row[0].equals(row[1])) {
            return switch (row[0]) {
                case "#", "%", "@", "&", "$" -> bet * 2;
                default -> 0;
            };
        }
        else if(row[0].equals(row[2])) {
            return switch (row[0]) {
                case "#", "%", "@", "&", "$" -> bet * 2;
                default -> 0;
            };
        }
        else if(row[1].equals(row[2])) {
            return switch (row[1]) {
                case "#", "%", "@", "&", "$" -> bet * 2;
                default -> 0;
            };
        }
        else if(row[0].equals(row[2])) {
            return switch (row[0]) {
                case "#", "%", "@", "&", "$" -> bet * 2;
                default -> 0;
            };
        }
        return 0;
    }
}
