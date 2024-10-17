import java.util.Scanner;

public class UserDetails {

    // 1. getRequirements method: displays program requirements
    public static void getRequirements() {
        System.out.println("Program prompts user for first name and age, then prints results.");
        System.out.println("1) getRequirements(): Void method displays program requirements.");
        System.out.println("2) getUserInput(): Void method prompts for user input, then calls two methods: myVoidMethod() and myValueReturningMethod().");
        System.out.println("3) myVoidMethod():");
        System.out.println("   a. Accepts two arguments: String and int.");
        System.out.println("   b. Prints user's first name and age.");
        System.out.println("4) myValueReturningMethod():");
        System.out.println("   a. Accepts two arguments: String and int.");
        System.out.println("   b. Returns String containing first name and age.");
        // Display Name 
        System.out.println("Jose Mon");
    }

    // 2. getUserInput method: prompts for user input
    public static void getUserInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter age: ");
        int age = sc.nextInt();

        // Calling the two methods
        myVoidMethod(firstName, age);
        System.out.println(myValueReturningMethod(firstName, age));
    }

    // 3. myVoidMethod: prints user's first name and age
    public static void myVoidMethod(String firstName, int age) {
        System.out.println("Void method call: " + firstName + " is " + age);
    }

    // 4. myValueReturningMethod: returns string with first name and age
    public static String myValueReturningMethod(String firstName, int age) {
        return "Value-returning method call: " + firstName + " is " + age;
    }

    public static void main(String[] args) {
        // Display program requirements
        getRequirements();
        
        // Get user input and call the methods
        getUserInput();
    }
}
