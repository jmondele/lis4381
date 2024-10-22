import java.util.InputMismatchException;
import java.util.Scanner;

public class LargestThreeNumbers {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Variables to store the three integer values
        int num1 = 0, num2 = 0, num3 = 0;

        // Input validation for first number
        num1 = getValidInteger(scanner, "first");

        // Input validation for second number
        num2 = getValidInteger(scanner, "second");

        // Input validation for third number
        num3 = getValidInteger(scanner, "third");

        // Evaluate the largest number
        int largest = findLargest(num1, num2, num3);

        // Output the result
        System.out.println("The largest number is: " + largest);
        
        // Display Name 
        System.out.println("Jose Mon");
    }

    // Function to get a valid integer input with a label for which number it is
    private static int getValidInteger(Scanner scanner, String ordinal) {
        int num = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print("Please enter " + ordinal + " number: ");
            try {
                num = scanner.nextInt();
                valid = true; // Input is valid, break out of the loop
            } catch (InputMismatchException e) {
                System.out.println("Not valid integer! Please try again.");
                scanner.next(); // Clear the invalid input
            }
        }
        return num;
    }

    // Function to find the largest of three numbers
    private static int findLargest(int num1, int num2, int num3) {
        int largest = num1;

        if (num2 > largest) {
            largest = num2;
        }
        if (num3 > largest) {
            largest = num3;
        }

        return largest;
    }
}
