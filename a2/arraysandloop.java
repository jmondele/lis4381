public class arraysandloop {
    public static void main(String[] args) {

        // Display Name 
        System.out.println("Jose Mon");
        System.out.println("Program loops throught array of strings");
        System.out.println("Use following values: dog, cat, bird, fish, insect.");
        System.out.println("Use following loop structures: for, enhanced for, while, do...while.");

        // Initialize the Array of strings
        String[] animals = {"dog", "cat", "bird", "fish", "insect"};

        // For loop (pretest)
        System.out.println("for loop:");
        for (int i = 0; i < animals.length; i++) {
            System.out.println(animals[i]);
        }

        // Enhanced for loop (for-each loop)
        System.out.println("\nEnhanced for loop:");
        for (String animal : animals) {
            System.out.println(animal);
        }

        // While loop (pretest)
        System.out.println("\nwhile loop:");
        int index = 0;
        while (index < animals.length) {
            System.out.println(animals[index]);
            index++;
        }

        // Do...while loop 
        System.out.println("\ndo...while loop:");
        index = 0;
        do {
            System.out.println(animals[index]);
            index++;
        } while (index < animals.length);
        
    }
    
}
