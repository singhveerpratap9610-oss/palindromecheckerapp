/**
 * ------------------------------------------------------------
 * MAIN CLASS - UseCase4PalindromeCheckerApp
 * ------------------------------------------------------------
 *
 * Use Case 4: Character Array Based Palindrome Check
 *
 * Description:
 * This class checks whether a string is a palindrome
 * by converting it into a character array and
 * comparing characters using the two-pointer technique.
 *
 * At this stage, the application:
 * - Converts string to char[]
 * - Uses two-pointer approach
 * - Compares start and end characters
 * - Displays validation result
 *
 * This introduces efficient index-based validation.
 *
 * @author Developer
 * @version 4.0
 */

import java.util.Scanner;

public class Main {

    /**
     * Application entry point for UC4.
     *
     * @param args Command-line arguments
     */
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================");
        System.out.println("Palindrome Checker - UC4");
        System.out.println("Character Array Validation");
        System.out.println("=================================");

        // Accept input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Convert string to char array
        char[] characters = input.toCharArray();

        int left = 0;
        int right = characters.length - 1;

        boolean isPalindrome = true;

        // Two-pointer comparison
        while (left < right) {
            if (characters[left] != characters[right]) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("Result: The string is a PALINDROME.");
        } else {
            System.out.println("Result: The string is NOT a palindrome.");
        }

        scanner.close();
    }
}