import java.util.Scanner;

public class AlphaNumericSpecial {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Program determines whether user-entered value is alpha, numeric, or special character.");
        System.out.println("References:");
        System.out.println("ASCII Background: https://en.wikipedia.org/wiki/ASCII");
        System.out.println("ASCII Character Table: https://www.ascii-code.com/");
        System.out.println("Lookup Tables: https://www.lookuptables.com/\n");
        System.out.println("JOSE MON");
        // Loop to run the character input process 4 times
        for (int i = 1; i <= 4; i++) {
            System.out.print("Enter character #" + i + ": ");
            String input = scanner.nextLine();

            if (input.isEmpty()) {
                System.out.println("No input entered. Please enter a valid character.");
            } else {
                // Use only the first character if multiple characters are entered
                char character = input.charAt(0);
                int asciiValue = (int) character;

                // Determine if character is alphabetic, numeric, or special
                if (Character.isAlphabetic(character)) {
                    System.out.println(character + " is alpha. ASCII value: " + asciiValue);
                } else if (Character.isDigit(character)) {
                    System.out.println(character + " is numeric. ASCII value: " + asciiValue);
                } else {
                    System.out.println(character + " is a special character. ASCII value: " + asciiValue);
                }
            }
            System.out.println(); // Blank line for formatting between entries
        }

        System.out.println("Program ended.");
        scanner.close();
    }
}
