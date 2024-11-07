import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListDemo {
    public static void main(String[] args) {
        // Create an ArrayList to hold animal names
        ArrayList<String> animals = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        // Initial instructions to the user
        System.out.println("Program populates ArrayList of strings with user-entered animal type values.");
        System.out.println("Examples: Polar bear, Guinea pig, dog, cat, bird.");
        System.out.println("Program continues to collect user-entered values until user types \"n\".");
        System.out.println("Program displays ArrayList values after each iteration, as well as size.\n");

        String continueInput = "y"; // Variable to control the loop
        
        // Loop to continue getting animal names until the user types "n"
        while (continueInput.equalsIgnoreCase("y")) {
            // Prompt user for an animal name
            System.out.print("Enter animal type: ");
            String animal = scanner.nextLine().trim(); // Get input and remove any surrounding whitespace
            animals.add(animal); // Add the entered animal name to the list

            // Display current elements in the ArrayList and its size
            System.out.println("ArrayList elements: " + animals);
            System.out.println("ArrayList size = " + animals.size());

            // Ask user if they want to continue
            System.out.print("\nContinue? Enter y or n: ");
            continueInput = scanner.nextLine().trim(); // Get input and remove any surrounding whitespace
            System.out.println(); // Extra line for formatting
        }

        // Program end message
        System.out.println("Program ended.");
        scanner.close(); // Close the scanner to avoid resource leaks
    }
}
