
package java8;

import java.util.Scanner;

interface Addition {
    int add(int a, int b);
}

public class LambdaExpressionExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Addition obj = (a, b) -> a + b;

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        int result = obj.add(a, b);

        System.out.println("Addition: " + result);

        sc.close();
    }
}
