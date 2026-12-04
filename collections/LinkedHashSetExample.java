
package collections;

import java.util.LinkedHashSet;
import java.util.Scanner;

public class LinkedHashSetExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedHashSet<Integer> set = new LinkedHashSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println("LinkedHashSet: " + set);

        System.out.print("Enter element to add: ");
        int value = sc.nextInt();

        set.add(value);

        System.out.println("After insertion: " + set);

        System.out.print("Enter element to remove: ");
        int remove = sc.nextInt();

        set.remove(remove);

        System.out.println("After removal: " + set);

        sc.close();
    }
}
