package collectionframework.Set;

import java.util.HashSet;

public class Hashset_ex {
    public static void main(String[] args) {
        HashSet<String> Fruit = new HashSet<>();
        Fruit.add("Banana");
        Fruit.add("Pinaaple");
        Fruit.add("Graprs");
        Fruit.add("Apple");
        System.out.println("Fruits :" + Fruit);

        Fruit.remove("Apple");
        Fruit.size();
        System.out.println("Weather this list contain banana :"+Fruit.contains("Banana"));

        for (String name :Fruit){
            System.out.println(name);
        }
    }
}
