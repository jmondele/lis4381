import java.util.Scanner;

public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // Display Name 
        System.out.println("Jose Mon");
        System.out.println("Program evaluates integers as even or odd.");
        System.out.println("Note: Program does *NOT* check for non-numeric characters.");
        
        // Asking for user input
        System.out.print("Enter integer: ");
        int number = scanner.nextInt();
        
        // Checking if the number is even or odd
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
        // close the scanner

        scanner.close();
    }
}


