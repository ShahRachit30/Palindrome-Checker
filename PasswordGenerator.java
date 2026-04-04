import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class PasswordGenerator {

    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String DIGITS = "0123456789";
    private static final String SPECIAL = "!@#$%^&*()-_=+[]{}|;:',.<>?/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Random Password Generator ===");

        int length = 16;
        while (true) {
            System.out.print("Enter password length (minimum 4, default 16): ");
            String lengthInput = scanner.nextLine();
            if (lengthInput.trim().isEmpty()) {
                break;
            }
            try {
                length = Integer.parseInt(lengthInput);
                if (length < 4) {
                    System.out.println("Length must be at least 4 for security and combining character sets.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        System.out.print("Include uppercase letters? (Y/n): ");
        boolean useUpper = !scanner.nextLine().trim().equalsIgnoreCase("n");

        System.out.print("Include numbers? (Y/n): ");
        boolean useDigits = !scanner.nextLine().trim().equalsIgnoreCase("n");

        System.out.print("Include special characters? (Y/n): ");
        boolean useSpecial = !scanner.nextLine().trim().equalsIgnoreCase("n");

        String password = generatePassword(length, true, useUpper, useDigits, useSpecial);
        
        System.out.println("\n----------------------------------");
        System.out.println("Generated Password: " + password);
        System.out.println("----------------------------------\n");
        
        scanner.close();
    }

    public static String generatePassword(int length, boolean useLower, boolean useUpper, boolean useDigits, boolean useSpecial) {
        StringBuilder characterPool = new StringBuilder();
        List<Character> passwordChars = new ArrayList<>();
        SecureRandom random = new SecureRandom();

        // Ensure at least one character of each selected type is included
        if (useLower) {
            characterPool.append(LOWERCASE);
            passwordChars.add(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        }
        if (useUpper) {
            characterPool.append(UPPERCASE);
            passwordChars.add(UPPERCASE.charAt(random.nextInt(UPPERCASE.length())));
        }
        if (useDigits) {
            characterPool.append(DIGITS);
            passwordChars.add(DIGITS.charAt(random.nextInt(DIGITS.length())));
        }
        if (useSpecial) {
            characterPool.append(SPECIAL);
            passwordChars.add(SPECIAL.charAt(random.nextInt(SPECIAL.length())));
        }

        // Fallback in case user manages to deselect everything (though the terminal flow doesn't allow deselecting lower)
        if (characterPool.length() == 0) {
            characterPool.append(LOWERCASE);
            passwordChars.add(LOWERCASE.charAt(random.nextInt(LOWERCASE.length())));
        }

        String poolStr = characterPool.toString();
        
        // Fill the rest of the password length
        while (passwordChars.size() < length) {
            int randomIndex = random.nextInt(poolStr.length());
            passwordChars.add(poolStr.charAt(randomIndex));
        }

        // Shuffle the characters so the required characters aren't always at the beginning
        Collections.shuffle(passwordChars, random);

        StringBuilder password = new StringBuilder(passwordChars.size());
        for (Character c : passwordChars) {
            password.append(c);
        }

        return password.toString();
    }
}
