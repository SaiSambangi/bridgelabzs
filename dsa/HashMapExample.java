
package dsa;

import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();

        map.put(101, "Sai");
        map.put(102, "Ravi");
        map.put(103, "Krishna");

        System.out.println(map);

        System.out.println("Value: " + map.get(102));

        map.remove(103);

        System.out.println("After removal: " + map);

        System.out.println("Contains key 101: "
                + map.containsKey(101));
    }
}
