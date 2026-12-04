
package design;

import java.util.Scanner;

public class YAGNIPrinciple {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        // Implement only the required addition feature
        int result = a + b;

        System.out.println("Addition: " + result);

        sc.close();
    }
}
