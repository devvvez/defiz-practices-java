// Arrays practice


import java.util.Scanner;

public class QUIZ {
    static void main() {

        String[] questions = {
                "What is the best programming language in the world? ",
                "Who's the creator of Linux kernel? ",
                "What is the shortcut for System.out.println(); ?",
                "What do you use internet explorer for? ",
                "What is the best linux distro in the world? "};

        String[][] options ={
                {"1. Java", "2. Rust", "3. Python", "4. Holy C"},
                {"1. I don't know", "2. Linus Torvalds", "3. Bill Gates", "4. Kurt Cobain"},
                {"1. SOS", "2. psvma", "3. sout", "4. souf"},
                {"1. To browse internet", "2. To wash your dishes", "3. To play offline games", "4. To download firefox"},
                {"1. Arch Linux", "2. Windows XP", "3. Ubuntu", "4. Gentoo Linux"}
        };

        int[] answers = {1, 2, 3, 4, 1};
        int score = 0;
        int guess = 0;
        String name;

        Scanner scanner = new Scanner(System.in);

        System.out.print("What's your name before we start? ");
        name = scanner.nextLine().trim();

        System.out.println("*************************");
        System.out.println("THE BEST PROGRAMMING QUIZ");
        System.out.println("*************************");

        for (int i = 0; i < questions.length; i++) {
            System.out.println(questions[i]);
            System.out.println("*************************");

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.println("*************************");
            System.out.print("ANSWER: ");

            guess = scanner.nextInt();

            if (guess == answers[i]){
                score++;
                System.out.println("CORRECT!");
            }
            else{
                System.out.println("WRONG!");
            }
        }

        scanner.close();

        switch(score){
            case 5 -> System.out.printf("5?!?! %s, you are an absolute legend.\n", name);
            case 4 -> System.out.printf("4?! %s, Nice!\n", name);
            case 3 -> System.out.printf("3? %s, Not bad!\n", name);
            case 2 -> System.out.printf("2: Hey %s, could have done better.\n", name);
            case 1 -> System.out.printf("1... %s, are you even a programmer?\n", name);
            case 0 -> System.out.printf("0. Call the police on %s.\n", name);
            default -> System.out.printf("Something went wrong!\n");
        }
    }
}