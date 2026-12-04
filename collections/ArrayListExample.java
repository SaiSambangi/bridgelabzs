
package collections;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Integer> list = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        System.out.println("Enter elements:");

        for (int i = 0; i < n; i++) {
            list.add(sc.nextInt());
        }

        System.out.println("ArrayList: " + list);

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        if (list.contains(key)) {
            System.out.println(key + " found in ArrayList");
        } else {
            System.out.println(key + " not found");
        }

        System.out.print("Enter index to remove: ");
        int index = sc.nextInt();

        if (index >= 0 && index < list.size()) {
            list.remove(index);
            System.out.println("After removal: " + list);
        } else {
            System.out.println("Invalid index");
        }

        sc.close();
    }
}
