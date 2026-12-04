
package regex;

import java.util.Scanner;

public class MobileNumberValidation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter mobile number: ");
        String mobile = sc.nextLine();

        if (mobile.matches("[6-9][0-9]{9}")) {
            System.out.println("Valid mobile number.");
        } else {
            System.out.println("Invalid mobile number.");
        }

        sc.close();
    }
}
