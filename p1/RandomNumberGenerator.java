import java.util.Random;
import java.util.Scanner;

public class RandomNumberGenerator {

    public static void main(String[] args) {
        // Constants for Integer MIN and MAX values
        final int MIN_VALUE = Integer.MIN_VALUE;
        final int MAX_VALUE = Integer.MAX_VALUE;

        System.out.println("Print minimum and maximum integer values.");
        System.out.println("Integer.MIN_VALUE = " + MIN_VALUE);
        System.out.println("Integer.MAX_VALUE = " + MAX_VALUE);
        // Display Name 
        System.out.println("Jose Mon");
        
        Scanner scanner = new Scanner(System.in);
        int numberOfIntegers = 0;

        // Input validation loop
        while (true) {
            System.out.print("Enter desired number of pseudo-random integers (min 1): ");
            if (scanner.hasNextInt()) {
                numberOfIntegers = scanner.nextInt();
                if (numberOfIntegers >= 1) {
                    break; // Valid input, exit the loop
                } else {
                    System.out.println("Number must be greater than 0. Please enter an integer greater than 0.");
                }
            } else {
                System.out.println("Not valid integer! Please try again.");
                scanner.next(); // Consume the invalid input
            }
        }

        Random random = new Random();

        // Generating and printing random numbers using different loops

        // For loop
        System.out.println("for loop:");
        for (int i = 0; i < numberOfIntegers; i++) {
            System.out.println(random.nextInt());
        }

        // Enhanced for loop (using array to demonstrate)
        System.out.println("Enhanced for loop:");
        int[] randomNumbers = new int[numberOfIntegers];
        for (int i = 0; i < numberOfIntegers; i++) {
            randomNumbers[i] = random.nextInt();
        }
        for (int num : randomNumbers) {
            System.out.println(num);
        }

        // While loop
        System.out.println("while loop:");
        int count = 0;
        while (count < numberOfIntegers) {
            System.out.println(random.nextInt());
            count++;
        }

        // Do-while loop
        System.out.println("do...while loop:");
        count = 0;
        do {
            System.out.println(random.nextInt());
            count++;
        } while (count < numberOfIntegers);
    }
}
