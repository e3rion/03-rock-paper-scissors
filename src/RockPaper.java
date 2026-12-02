import java.util.Scanner;
import java.util.Random;


public class RockPaper {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int gameChoice;
        int winsNeeded;
        int userWins;
        int computerWins;
        int ties;
        String userHand;
        String computerHand;

        System.out.println("Welcome to the " + "ROCK PAPER and SCISSORS" + " Game !");


        while (true) {


            do {
                System.out.println("1. Best of 3 (First to win 2 rounds)\n" +
                        "2. Best of 5 (First to win 3 rounds)\n" +
                        "3. Quit Game\n");
                System.out.println("Choose the gamemode: ");
                if (scanner.hasNextInt()) {
                    gameChoice = scanner.nextInt();
                    if (gameChoice < 1 || gameChoice > 3) {
                        System.out.println("Invalid option, try again.\n");
                    }
                } else {
                    scanner.next();
                    System.out.println("That's not a number, try again !\n");
                    gameChoice = 0;
                }

            } while (gameChoice < 1 || gameChoice > 3);

            if (gameChoice == 3) {
                break;
            }

            if (gameChoice == 1) {
                winsNeeded = 2;
                System.out.println("You chose: BEST OF 3 !\n");
            } else {
                winsNeeded = 3;
                System.out.println("You chose: BEST OF 5 !\n");
            }


            userWins = 0;
            computerWins = 0;
            ties = 0;

            while (userWins < winsNeeded && computerWins < winsNeeded) {
                System.out.println("Rock, paper or scissors: ");
                userHand = scanner.next().toLowerCase();
                if (!userHand.equals("rock") && !userHand.equals("paper") && !userHand.equals("scissors")) {
                    System.out.println("Invalid hand, try again !");
                    continue;
                }

                int randomi = random.nextInt(3);

                if (randomi == 0) {
                    computerHand = "rock";
                } else if (randomi == 1) {
                    computerHand = "paper";
                } else {
                    computerHand = "scissors";
                }

                System.out.println("Your hand: " + userHand + " || " + "Computer's hand: " + computerHand);

                if (userHand.equals(computerHand)) {
                    System.out.println("It's a TIE ! Intense 🔥");
                    ties++;
                } else if ((userHand.equals("rock") && computerHand.equals("scissors")) ||
                        (userHand.equals("paper") && computerHand.equals("rock")) ||
                        (userHand.equals("scissors") && computerHand.equals("paper"))) {
                    System.out.println("You win this round !");
                    userWins++;
                } else {
                    System.out.println("The Computer wins this round !");
                    computerWins++;
                }

                System.out.println("The score is: " + "You: " + userWins + " ||  Computer: " + computerWins + " ||  Ties: " +ties);


            }
            if (userWins == winsNeeded){
                System.out.println("\nYou WON ! 🥳\n");
            }else{
                System.out.println("The Computer won ! 💔");
            }
        }


        scanner.close();


    }


}
