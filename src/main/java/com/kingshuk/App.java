import java.util.Random;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int userScore = 0;
        int computerScore = 0;

        String[] choices = {"rock", "paper", "scissors"};

        System.out.println("🎮 Rock Paper Scissors Game");
        System.out.println("Type rock, paper, or scissors");
        System.out.println("Type exit to quit\n");

        while (true) {
            System.out.print("Your choice: ");
            String userChoice = sc.nextLine().toLowerCase();

            if (userChoice.equals("exit")) {
                break;
            }

            if (!userChoice.equals("rock") &&
                !userChoice.equals("paper") &&
                !userChoice.equals("scissors")) {

                System.out.println("❌ Invalid choice. Try again.\n");
                continue;
            }

            String computerChoice = choices[random.nextInt(3)];
            System.out.println("Computer chose: " + computerChoice);

            // Game logic
            if (userChoice.equals(computerChoice)) {
                System.out.println("🤝 It's a tie!");
            }
            else if (
                (userChoice.equals("rock") && computerChoice.equals("scissors")) ||
                (userChoice.equals("paper") && computerChoice.equals("rock")) ||
                (userChoice.equals("scissors") && computerChoice.equals("paper"))
            ) {
                System.out.println("✅ You win!");
                userScore++;
            }
            else {
                System.out.println("❌ Computer wins!");
                computerScore++;
            }

            System.out.println("Score → You: " + userScore + " | Computer: " + computerScore);
            System.out.println();
        }

        System.out.println("\nFinal Score → You: " + userScore + " | Computer: " + computerScore);
        System.out.println("Thanks for playing!");

        sc.close();
    }
}
