import java.util.Random;
import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) {
        String[] words = {"ANIMATION", "PROGRAMMING", "SCULPTURE", "CODE", "DISTANCE"};
        Random random = new Random();
        int index = random.nextInt(words.length);
        String word = words[index];

        boolean[] revealed = new boolean[word.length()];
        boolean[] guessedLetters = new boolean[26];

        Scanner sc = new Scanner(System.in);
        int score = 0;
        int attempts = 6;
        int revealedCount = 0;
        while (true) {
            System.out.print("Word: ");
            for (int i = 0; i < word.length(); i++) {
                if (revealed[i]) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Score: " + score);
            System.out.println("Attempts left: " + attempts);
            System.out.print("Guess: ");
            String letter = sc.nextLine().trim().toUpperCase();
            if (letter.length() != 1 ||
                    letter.charAt(0) < 'A' ||
                    letter.charAt(0) > 'Z') {
                System.out.println("Error! Enter only ONE letter A-Z.");
                continue;
            }
            char guess = letter.charAt(0);
            int letterIndex = guess - 'A';
            if (guessedLetters[letterIndex]) {
                System.out.println("You already guessed this letter!");
                continue;
            }
            guessedLetters[letterIndex] = true;
            int newlyRevealed = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == guess && !revealed[i]) {
                    revealed[i] = true;
                    newlyRevealed++;
                    revealedCount++;
                }
            }
            if (newlyRevealed > 0) {
                score += newlyRevealed * 10;
                System.out.println("Correct! +" +
                        (newlyRevealed * 10) + " points.");
            } else {
                attempts--;
                System.out.println("Wrong! -1 attempt.");
            }
            System.out.print("Word: ");
            for (int i = 0; i < word.length(); i++) {
                if (revealed[i]) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Score: " + score);
            System.out.println("Attempts left: " + attempts);
            if (revealedCount == word.length()) {
                System.out.println();
                System.out.println("Congratulations! You win!");
                System.out.println("The word was: " + word);
                System.out.println("Final score: " + score);
                break;
            }

            if (attempts == 0) {
                System.out.println();
                System.out.println("you lose");
                System.out.println("The word was: " + word);
                System.out.println("Final score: " + score);
                break;
            }
        }
    }
}