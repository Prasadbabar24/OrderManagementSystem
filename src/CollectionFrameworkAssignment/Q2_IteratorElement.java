package CollectionFrameworkAssignment;

import java.util.HashMap;
import java.util.Map;

public class Q2_IteratorElement {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Alice", 10);
        map.put("Bob", 20);
        map.put("Charlie", 30);
        map.put("Akash", 50);
        map.put("Aman", 60);
        map.put("Charlie", 40);
        System.out.println(map.entrySet());

        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey());
            System.out.println("Key : " + entry.getKey() + "    Value: " + entry.getValue());
        }
    }
}
