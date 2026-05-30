import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

  private int secretNumber;
  private int attempts;
  private final int MAX_ATTEMPTS = 3;

  // Constructor
  public NumberGuessingGame() {
    Random random = new Random();
    this.secretNumber = random.nextInt(10) + 1; // 1 to 10
    this.attempts = MAX_ATTEMPTS;
  }


  // Start the game
  public void startGame() {
    Scanner scanner = new Scanner(System.in);

    System.out.println("🎮 Welcome to the Number Guessing Game!");
    System.out.println("Guess a number between 1 and 10.");
    System.out.println("You have " + MAX_ATTEMPTS + " attempts.\n");

    while (attempts > 0) {
      System.out.print("Enter your guess: ");
      int guess = scanner.nextInt();

      checkGuess(guess);

      if (isGameOver()) {
        break;
      }
    }

    scanner.close();
  }

  // Check user guess
  private void checkGuess(int guess) {
    if (guess == secretNumber) {
      System.out.println("🎉 Correct! You win!");
      attempts = 0; // End game
    } else if (guess < secretNumber) {
      attempts--;
      System.out.println("📉 Too Low!");
      showRemainingAttempts();
    } else {
      attempts--;
      System.out.println("📈 Too High!");
      showRemainingAttempts();
    }
  }

  // Display remaining attempts
  private void showRemainingAttempts() {
    if (attempts > 0) {
      System.out.println("Remaining attempts: " + attempts + "\n");
    }
  }

  // Check if game is over
  private boolean isGameOver() {
    if (attempts == 0) {
      if (secretNumber != 0) {
        System.out.println("❌ Game Over! The number was: " + secretNumber);
      }
      return true;
    }
    return false;
  }

  // Main method
  public static void main(String[] args) {
    NumberGuessingGame game = new NumberGuessingGame();
    game.startGame();
  }
}