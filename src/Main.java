/**
 * ================================================================
 * MAIN CLASS – UseCase1PalindromeCheckerApp
 * ================================================================
 *
 * Use Case 1: Application Entry & Welcome Message
 *
 * Description:
 * This class represents the entry point of the
 * Palindrome Checker Management System.
 *
 * At this stage, the application:
 * - Starts execution from the main() method
 * - Displays a welcome message
 * - Shows application version
 *
 * No palindrome logic is implemented yet.
 *
 * The goal is to establish a clear startup flow.
 *
 * @author Developer
 * @version 1.0
 */
public class Main {

    /**
     * Application entry point.
     *
     * This is the first method executed by the JVM
     * when the program starts.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {
        // Application details
        final String APP_NAME = "Palindrome Checker App";
        final String APP_VERSION = "1.0";

        // Display welcome message and application version
        System.out.println("========================================");
        System.out.println(" Welcome to " + APP_NAME);
        System.out.println(" Version: " + APP_VERSION);
        System.out.println("========================================");

        // Next steps placeholder or exit message
        System.out.println("Application started successfully. Ready for next use case.");
    }
}