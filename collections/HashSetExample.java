
package collections;

import java.util.HashSet;
import java.util.Scanner;

public class HashSetExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashSet<Integer> set = new HashSet<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            set.add(sc.nextInt());
        }

        System.out.println("HashSet: " + set);

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        if (set.contains(key)) {
            System.out.println(key + " exists in HashSet");
        } else {
            System.out.println(key + " does not exist");
        }

        System.out.print("Enter element to remove: ");
        int remove = sc.nextInt();

        set.remove(remove);

        System.out.println("After removal: " + set);

        sc.close();
    }
}
