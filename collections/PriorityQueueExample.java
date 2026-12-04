
package collections;

import java.util.PriorityQueue;
import java.util.Scanner;

public class PriorityQueueExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            queue.add(sc.nextInt());
        }

        System.out.println("PriorityQueue: " + queue);

        System.out.println("Highest priority element: " + queue.peek());

        System.out.print("Enter element to add: ");
        int value = sc.nextInt();

        queue.add(value);

        System.out.println("After insertion: " + queue);

        System.out.println("Removing elements by priority:");

        while (!queue.isEmpty()) {
            System.out.print(queue.poll() + " ");
        }

        sc.close();
    }
}
