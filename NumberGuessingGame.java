public class NumberGuessingGame {
    public static void main(String[] args) {
        int secretNumber = 7;
        int[] guesses = {3, 9, 7};

        printHeader();
        playGame(secretNumber, guesses);
    }

    public static void printHeader() {
        System.out.println("Number Guessing Game");
        System.out.println("----------------------------");
    }

    public static void playGame(int secretNumber, int[] guesses) {
        boolean isCorrect = false;

        for (int i = 0; i < guesses.length; i++) {
            int guess = guesses[i];
            System.out.println("Attempt " + (i + 1) + ": " + guess);

            if (guess == secretNumber) {
                System.out.println("Correct! You guessed the number.");
                isCorrect = true;
                break;
            } else if (guess < secretNumber) {
                System.out.println("Too low.");
            } else {
                System.out.println("Too high.");
            }
        }

        if (!isCorrect) {
            System.out.println("Game over. The secret number was " + secretNumber + ".");
        }
    }
}
