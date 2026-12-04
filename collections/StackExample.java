
package collections;

import java.util.Stack;
import java.util.Scanner;

public class StackExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stack<Integer> stack = new Stack<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter stack elements:");

        for (int i = 0; i < n; i++) {
            stack.push(sc.nextInt());
        }

        System.out.println("Stack: " + stack);

        System.out.println("Top element: " + stack.peek());

        System.out.print("Enter element to push: ");
        int value = sc.nextInt();

        stack.push(value);

        System.out.println("After push: " + stack);

        System.out.println("Popped element: " + stack.pop());

        System.out.println("After pop: " + stack);

        sc.close();
    }
}
