import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        int count = 0;

        // Condition 1: Length >= 8
        if (password.length() >= 8) {
            count++;
        }

        // Condition 2: At least one digit
        if (password.matches(".*[0-9].*")) {
            count++;
        }

        // Condition 3: At least one uppercase letter
        if (password.matches(".*[A-Z].*")) {
            count++;
        }

        // Condition 4: At least one special character
        if (password.matches(".*[^a-zA-Z0-9].*")) {
            count++;
        }

        // Checking strength
        if (count == 4) {
            System.out.println("Strong Password");
        } else if (count >= 2) {
            System.out.println("Medium Password");
        } else {
            System.out.println("Weak Password");
        }

        sc.close();
    }
}