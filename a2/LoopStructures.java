import java.util.Random;
import java.util.Scanner;

public class LoopStructures {

    public static void main(String[] args) {
        // Print minimum and maximum integer values in Java
        System.out.println("Print minimum and maximum integer values.");
        System.out.println("Program prompts user to enter desired number of pseudorandom-generated integers (min 1).");
        System.out.println("Use following loop structures: for, enhanced for, while, do...while.");
        System.out.println();
        System.out.println("Integer.MIN_VALUE = " + Integer.MIN_VALUE);
        System.out.println("Integer.MAX_VALUE = " + Integer.MAX_VALUE);

         // Display Name 
         System.out.println("Jose Mon");

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Ask user for the number of random numbers to generate
        System.out.print("\nEnter desired number of pseudorandom-generated integers (min 1): ");
        int num = scanner.nextInt();
        while (num < 1) {
            System.out.print("Please enter a valid number (min 1): ");
            num = scanner.nextInt();
        }

        System.out.println("\nfor loop:");
        // Generate random numbers using a for loop
        for (int i = 0; i < num; i++) {
            int randomNumber = random.nextInt();
            System.out.println(randomNumber);
        }

        System.out.println("\nEnhanced for loop:");
        // Using an enhanced for loop, generate the numbers in an array first
        int[] numbers = new int[num];
        for (int i = 0; i < num; i++) {
            numbers[i] = random.nextInt();
        }
        for (int number : numbers) {
            System.out.println(number);
        }

        System.out.println("\nwhile loop:");
        // Generate random numbers using a while loop
        int counter = 0;
        while (counter < num) {
            int randomNumber = random.nextInt();
            System.out.println(randomNumber);
            counter++;
        }

        System.out.println("\ndo...while loop:");
        // Generate random numbers using a do...while loop
        int count = 0;
        do {
            int randomNumber = random.nextInt();
            System.out.println(randomNumber);
            count++;
        } while (count < num);

        scanner.close();
    }
}
