
package java8;

import java.util.Scanner;
import java.util.function.Function;

public class FunctionExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Function<Integer, Integer> square = number -> number * number;

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int result = square.apply(number);

        System.out.println("Square: " + result);

        sc.close();
    }
}
