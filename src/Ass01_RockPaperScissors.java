import java.util.Scanner;

public class Ass01_RockPaperScissors {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String playerAMove;
        String playerBMove;
        String playAgain;

        do {
            // Get valid move from Player A
            do {
                System.out.print("Player A, enter your move (R, P, S): ");
                playerAMove = scanner.next();

                if (!playerAMove.equalsIgnoreCase("R") &&
                        !playerAMove.equalsIgnoreCase("P") &&
                        !playerAMove.equalsIgnoreCase("S")) {
                    System.out.println("Invalid move. Please enter R, P, or S.");
                }

            } while (!playerAMove.equalsIgnoreCase("R") &&
                    !playerAMove.equalsIgnoreCase("P") &&
                    !playerAMove.equalsIgnoreCase("S"));

            playerAMove = playerAMove.toUpperCase();

            // Get valid move from Player B
            do {
                System.out.print("Player B, enter your move (R, P, S): ");
                playerBMove = scanner.next();

                if (!playerBMove.equalsIgnoreCase("R") &&
                        !playerBMove.equalsIgnoreCase("P") &&
                        !playerBMove.equalsIgnoreCase("S")) {
                    System.out.println("Invalid move. Please enter R, P, or S.");
                }

            } while (!playerBMove.equalsIgnoreCase("R") &&
                    !playerBMove.equalsIgnoreCase("P") &&
                    !playerBMove.equalsIgnoreCase("S"));

            playerBMove = playerBMove.toUpperCase();

            // Display results
            System.out.println("\n--- Results ---");

            if (playerAMove.equals(playerBMove)) {
                System.out.println(playerAMove + " vs " + playerBMove + " it's a Tie!");

            } else if (playerAMove.equals("R") && playerBMove.equals("S")) {
                System.out.println("Rock breaks Scissors");
                System.out.println("Player A wins!");

            } else if (playerAMove.equals("S") && playerBMove.equals("R")) {
                System.out.println("Rock breaks Scissors");
                System.out.println("Player B wins!");

            } else if (playerAMove.equals("P") && playerBMove.equals("R")) {
                System.out.println("Paper covers Rock");
                System.out.println("Player A wins!");

            } else if (playerAMove.equals("R") && playerBMove.equals("P")) {
                System.out.println("Paper covers Rock");
                System.out.println("Player B wins!");

            } else if (playerAMove.equals("S") && playerBMove.equals("P")) {
                System.out.println("Scissors cuts Paper");
                System.out.println("Player A wins!");

            } else if (playerAMove.equals("P") && playerBMove.equals("S")) {
                System.out.println("Scissors cuts Paper");
                System.out.println("Player B wins!");
            }

            System.out.println();

            // Ask to play again
            System.out.print("Would you like to play again? [Y/N]: ");
            playAgain = scanner.next();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("Thanks for playing!");
        scanner.close();
    }
}