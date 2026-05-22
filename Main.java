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
        User Ahmed = new User("ahmed", 27, User.MemberShip.Silver);
        Ahmed.hello();
    }
}
