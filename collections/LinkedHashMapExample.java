
package collections;

import java.util.LinkedHashMap;
import java.util.Scanner;

public class LinkedHashMapExample {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            System.out.print("Enter employee ID: ");
            int id = sc.nextInt();

            System.out.print("Enter employee name: ");
            String name = sc.next();

            map.put(id, name);
        }

        System.out.println("Employee Details: " + map);

        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        if (map.containsKey(id)) {
            System.out.println("Employee Name: " + map.get(id));
        } else {
            System.out.println("Employee not found");
        }

        System.out.print("Enter new employee ID: ");
        int newId = sc.nextInt();

        System.out.print("Enter new employee name: ");
        String newName = sc.next();

        map.put(newId, newName);

        System.out.println("Updated Employee Details: " + map);

        sc.close();
    }
}
