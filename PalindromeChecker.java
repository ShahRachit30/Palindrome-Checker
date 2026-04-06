import java.util.Scanner;

public class PalindromeChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("          Palindrome Checker             ");
        System.out.println("=========================================");
        
        while (true) {
            System.out.print("\nEnter a word or phrase (or type 'exit' to quit): ");
            String input = scanner.nextLine();
            
            if (input.trim().equalsIgnoreCase("exit")) {
                System.out.println("Exiting the program. Goodbye!");
                break;
            }
            
            if (input.trim().isEmpty()) {
                System.out.println("Please enter a valid string.");
                continue;
            }
            
            if (isPalindrome(input)) {
                System.out.println("Result: '" + input + "' IS a palindrome! ✅");
            } else {
                System.out.println("Result: '" + input + "' is NOT a palindrome. ❌");
            }
        }
        
        scanner.close();
    }
    
    /**
     * Checks if a given string is a palindrome.
     * Ignores spaces, punctuation, and case sensitivity.
     */
    public static boolean isPalindrome(String str) {
        // Remove all non-alphanumeric characters and convert to lowercase
        // This makes it work for phrases like "A man, a plan, a canal: Panama"
        String cleanStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        
        int left = 0;
        int right = cleanStr.length() - 1;
        
        while (left < right) {
            if (cleanStr.charAt(left) != cleanStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
}
