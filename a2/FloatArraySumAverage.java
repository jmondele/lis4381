import java.util.InputMismatchException;
import java.util.Scanner;
import java.math.RoundingMode;
import java.text.DecimalFormat;

public class FloatArraySumAverage {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int arraySize = 0;
        float sum = 0;
        float average = 0;

        // Input validation for array size (must be an integer)
        while (true) {
            System.out.print("Please enter array size: ");
            try {
                arraySize = scanner.nextInt();
                if (arraySize > 0) {
                    break; // Exit loop if input is valid and positive
                } else {
                    System.out.println("Array size must be greater than 0. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Not valid integer! Please try again.");
                scanner.next(); // Clear invalid input
            }
        }

        // Create array of floats based on valid array size
        float[] numbers = new float[arraySize];

        // Input validation for float numbers
        for (int i = 0; i < arraySize; i++) {
            while (true) {
                System.out.print("Enter num " + (i + 1) + ": ");
                try {
                    numbers[i] = scanner.nextFloat();
                    break; // Exit loop if input is valid float
                } catch (InputMismatchException e) {
                    System.out.println("Not valid number! Please try again.");
                    scanner.next(); // Clear invalid input
                }
            }
        }

        // Calculate sum
        for (float num : numbers) {
            sum += num;
        }

        // Calculate average
        average = sum / arraySize;

        // Formatting to two decimal places
        DecimalFormat df = new DecimalFormat("#.##");
        df.setRoundingMode(RoundingMode.HALF_UP);

        // Display results
        System.out.print("Numbers entered: ");
        for (float num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println("Sum: " + df.format(sum));
        System.out.println("Average: " + df.format(average));
        // Display Name 
        System.out.println("Jose Mon");
    }
}
