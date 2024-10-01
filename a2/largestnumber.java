import java.util.Scanner;

public class largestnumber {
    public static void main(String[] args) {
        // Create a scanner object to read input
        Scanner input = new Scanner(System.in);
        
        // Display Name 
        System.out.println("Jose Mon");


        // Display program purpose
        System.out.println("Program evaluates largest of two integers.");
        System.out.println("Note: Program does *not* check for non-numeric characters or non-integer values.");

        // Prompt the user to enter two integers
        System.out.print("Enter first integer: ");
        int firstNumber = input.nextInt();

        System.out.print("Enter second integer: ");
        int secondNumber = input.nextInt();

        // Compare the two integers and output the result
        if (firstNumber > secondNumber) {
            System.out.println(firstNumber + " is larger than " + secondNumber);
        } else if (firstNumber < secondNumber) {
            System.out.println(secondNumber + " is larger than " + firstNumber);
        } else {
            System.out.println("Integers are equal.");
        }

        // Close the scanner object
        input.close();
    }
}
