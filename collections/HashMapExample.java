
package collections;

import java.util.HashMap;
import java.util.Scanner;

public class HashMapExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<Integer, String> map = new HashMap<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter student name: ");
            String name = sc.next();

            map.put(id, name);
        }

        System.out.println("Student Details: " + map);

        System.out.print("Enter ID to search: ");
        int searchId = sc.nextInt();

        if (map.containsKey(searchId)) {
            System.out.println("Student Name: " + map.get(searchId));
        } else {
            System.out.println("Student not found");
        }

        System.out.print("Enter ID to remove: ");
        int removeId = sc.nextInt();

        map.remove(removeId);

        System.out.println("After removal: " + map);

        sc.close();
    }
}
