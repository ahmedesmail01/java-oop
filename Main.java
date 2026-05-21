/**
 * Welcome to your first Java program!
 * 
 * In Java, all code must reside inside a class.
 * The filename must match the name of the public class exactly (e.g., Main.java -> class Main).
 */
public class Main {

    /**
     * The main method is the entry point of any Java application.
     * When you run the program, the Java Virtual Machine (JVM) looks for this method to start execution.
     * 
     * @param args Command-line arguments passed to the program (if any)
     */
    public static void main(String[] args) {
        // Print a welcoming message to the console
        System.out.println("=========================================");
        System.out.println("✨ Welcome to your Java Learning Journey! ✨");
        System.out.println("=========================================");
        
        // 1. Basic Variables and Data Types
        String language = "Java";
        int releaseYear = 1995;
        double currentVersion = 26.0;
        boolean isAwesome = true;
        String myName = "Ahmed";
        System.out.println("\n--- Let's look at some Java facts: ---");
        System.out.println("Language: " + language);
        System.out.println("First released in: " + releaseYear);
        System.out.println("Using Java version: " + currentVersion);
        System.out.println("Is Java awesome? " + isAwesome);
        System.out.printf("hello %s ", myName);
        
        // 2. Control Flow (Simple If-Else)
        System.out.println("\n--- Conditional Statement Example: ---");
        if (isAwesome) {
            System.out.println("Great choice! Java is widely used for web development, mobile apps, big data, and more.");
        } else {
            System.out.println("Give it a chance! You might fall in love with it.");
        }
        
        // 3. Calling a Helper Method
        System.out.println("\n--- Call to a Method: ---");
        int num1 = 10;
        int num2 = 32;
        int sum = addNumbers(num1, num2);
        System.out.println("The sum of " + num1 + " and " + num2 + " is: " + sum);
        
        System.out.println("\n=========================================");
        System.out.println("🎉 You successfully ran your first Java code!");
        System.out.println("=========================================");
    }

    /**
     * A simple helper method that takes two integers and returns their sum.
     */
    public static int addNumbers(int a, int b) {
        return a + b;
    }
}
