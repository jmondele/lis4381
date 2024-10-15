import java.util.Scanner;

public class DecisionStructures {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        // Display instructions
        System.out.println("Program evaluates user-entered characters.");
        System.out.println("Use the following characters: W or w (Work), C or c (Cell), H or h (Home), N or n (None).");
        System.out.println("Use following decision structures: if...else, and switch.");
        System.out.println("Phone types: W or w (work), C or c (cell), H or h (home), N or n (none).");

        // Display Name 
        System.out.println("Jose Mon");

        // Prompt user for input
        System.out.print("Enter phone type: ");
        char phoneType = scanner.next().charAt(0);

        // Decision structure using if...else
        System.out.println("\nif...else:");
        if (phoneType == 'W' || phoneType == 'w') {
            System.out.println("Phone type: work");
        } else if (phoneType == 'C' || phoneType == 'c') {
            System.out.println("Phone type: cell");
        } else if (phoneType == 'H' || phoneType == 'h') {
            System.out.println("Phone type: home");
        } else if (phoneType == 'N' || phoneType == 'n') {
            System.out.println("Phone type: none");
        } else {
            System.out.println("Incorrect character entry.");
        }

        // Using switch
        System.out.println("\nswitch:");
        switch (phoneType) {
            case 'W':
            case 'w':
                System.out.println("Phone type: work");
                break;
            case 'C':
            case 'c':
                System.out.println("Phone type: cell");
                break;
            case 'H':
            case 'h':
                System.out.println("Phone type: home");
                break;
            case 'N':
            case 'n':
                System.out.println("Phone type: none");
                break;
            default:
                System.out.println("Incorrect character entry.");
                break;
        }

        // Closing The scanner
        scanner.close();
    }
}
