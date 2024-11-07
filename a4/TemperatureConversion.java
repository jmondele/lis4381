import java.util.Scanner;

public class TemperatureConversion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continueInput = "y"; // Variable to control the loop

        System.out.println("Temperature Conversion Program");
        System.out.println("Program converts user-entered temperatures into Fahrenheit or Celsius scales.");
        System.out.println("Program continues to prompt for user entry until no longer requested.");
        System.out.println("Note: upper or lower case letters permitted. Though, incorrect entries are not permitted.");
        System.out.println("Note: Program does not validate numeric data (optional requirement).");
        System.out.println("JOSE MON");
        System.out.println();

        while (continueInput.equalsIgnoreCase("y")) {
            System.out.print("Fahrenheit to Celsius? Type \"f\", or Celsius to Fahrenheit? Type \"c\": ");
            String conversionType = scanner.nextLine().trim().toLowerCase();

            if (conversionType.equals("f")) {
                // Fahrenheit to Celsius conversion
                System.out.print("Enter temperature in Fahrenheit: ");
                double fahrenheit = scanner.nextDouble();
                double celsius = (fahrenheit - 32) * 5 / 9;
                System.out.printf("Temperature in Celsius = %.1f\n", celsius);
            } else if (conversionType.equals("c")) {
                // Celsius to Fahrenheit conversion
                System.out.print("Enter temperature in Celsius: ");
                double celsius = scanner.nextDouble();
                double fahrenheit = (celsius * 9 / 5) + 32;
                System.out.printf("Temperature in Fahrenheit = %.1f\n", fahrenheit);
            } else {
                System.out.println("Incorrect entry. Please try again.");
                continue; // Skip the rest of the loop and prompt again
            }

            // Clear the buffer
            scanner.nextLine();

            // Ask if the user wants to continue
            System.out.print("\nDo you want to convert a temperature (y or n)? ");
            continueInput = scanner.nextLine().trim();
            System.out.println(); // Blank line for formatting
        }

        System.out.println("Thank you for using our Temperature Conversion Program!");
        scanner.close();
    }
}
