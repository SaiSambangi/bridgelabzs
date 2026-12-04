
package java8;

import java.util.Scanner;
import java.util.function.Supplier;

public class SupplierExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Supplier<Integer> getNumber = () -> {
            System.out.print("Enter a number: ");
            return sc.nextInt();
        };

        int number = getNumber.get();

        System.out.println("Supplied number: " + number);

        sc.close();
    }
}
