
package collections;

import java.util.LinkedList;
import java.util.Scanner;

public class LinkedListExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedList<Integer> list = new LinkedList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        System.out.println("LinkedList: " + list);

        System.out.print("Enter element to add at first: ");
        int first = sc.nextInt();
        list.addFirst(first);

        System.out.print("Enter element to add at last: ");
        int last = sc.nextInt();
        list.addLast(last);

        System.out.println("After insertion: " + list);

        list.removeFirst();

        System.out.println("After removing first element: " + list);

        list.removeLast();

        System.out.println("After removing last element: " + list);

        sc.close();
    }
}
