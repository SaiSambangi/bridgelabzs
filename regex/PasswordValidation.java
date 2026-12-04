
package regex;

import java.util.Scanner;

public class PasswordValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        String pattern = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$";

        if (password.matches(pattern)) {
            System.out.println("Strong password.");
        } else {
            System.out.println("Weak password.");
        }

        sc.close();
    }
}
