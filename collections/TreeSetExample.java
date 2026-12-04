
package collections;

import java.util.TreeSet;
import java.util.Scanner;

public class TreeSetExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeSet<Integer> set = new TreeSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println("TreeSet: " + set);

        System.out.println("Smallest element: " + set.first());
        System.out.println("Largest element: " + set.last());

        System.out.print("Enter element to remove: ");
        int remove = sc.nextInt();

        set.remove(remove);

        System.out.println("After removal: " + set);

        sc.close();
    }
}
