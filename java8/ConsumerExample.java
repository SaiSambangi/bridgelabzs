
package java8;

import java.util.Scanner;
import java.util.function.Consumer;

public class ConsumerExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Consumer<String> display =
                name -> System.out.println("Welcome " + name);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        display.accept(name);

        sc.close();
    }
}
