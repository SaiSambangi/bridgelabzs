
package regex;

import java.util.Scanner;

public class NumberValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        String number = sc.nextLine();

        if (number.matches("[0-9]+")) {
            System.out.println("Valid positive integer.");
        } else {
            System.out.println("Invalid integer.");
        }

        sc.close();
    }
}
