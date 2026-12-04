
package collections;

import java.util.TreeMap;
import java.util.Scanner;

public class TreeMapExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TreeMap<Integer, String> map = new TreeMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter student name: ");
            String name = sc.next();

            map.put(id, name);
        }

        System.out.println("Sorted Student Details: " + map);

        System.out.println("First Entry: " + map.firstEntry());
        System.out.println("Last Entry: " + map.lastEntry());

        System.out.print("Enter ID to remove: ");
        int removeId = sc.nextInt();

        map.remove(removeId);

        System.out.println("After removal: " + map);

        sc.close();
    }
}
