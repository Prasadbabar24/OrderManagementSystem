package collectionframework.Map;

import java.util.LinkedHashMap;

public class LinkedHashMapExample {
    public static void main(String[] args) {
        //Creating a LHM
        LinkedHashMap<String, String> linkedMap = new LinkedHashMap<>();

        // put() method to add key-value pairs
        linkedMap.put("Krishna", "Manager");
        linkedMap.put("Govind", "Developer");
        linkedMap.put("Gopal", "Tester");
        System.out.println(linkedMap);

        System.out.println(linkedMap.reversed());
        System.out.println(linkedMap.isEmpty());

        //get() method - Retrieves value by key
        System.out.println("Role of Krishna : "+ linkedMap.get("Krishna"));

        //containsKey()
        //containsValue()
        //remove()
        //keySet()

        //values() method - Get all values
        System.out.println("Values : " + linkedMap.values());
        System.out.println("keys : " + linkedMap.keySet());
        //entrySet()
    }
}

