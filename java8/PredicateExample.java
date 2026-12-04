
package java8;

import java.util.Scanner;
import java.util.function.Predicate;

public class PredicateExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Predicate<Integer> isEven = number -> number % 2 == 0;

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        if (isEven.test(number)) {
            System.out.println(number + " is Even");
        } else {
            System.out.println(number + " is Odd");
        }

        sc.close();
    }
}
