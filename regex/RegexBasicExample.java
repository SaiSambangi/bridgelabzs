
package regex;

import java.util.Scanner;

public class RegexBasicExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = sc.nextLine();

        if (input.matches("[a-zA-Z]+")) {
            System.out.println("Only alphabets are present.");
        } else {
            System.out.println("String contains other characters.");
        }

        sc.close();
    }
}
