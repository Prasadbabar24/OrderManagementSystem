package collectionframework.Map;

import java.util.Arrays;
import java.util.Hashtable;

public class HashTable_ex {
    public static void main(String[] args) {
        Hashtable<Integer, String> sdata = new Hashtable<>();

        sdata.put(3, "Rohit");
        sdata.put(2, "Bhagi");
        sdata.put(1, "Prasad");
        sdata.put(5, "Prasad45");
        sdata.put(8, "Prasad45ag");
        sdata.put(6, "Prasasdgd45");
        sdata.put(15, "Pzsfrasad45");
        sdata.put(11, "Pzsfrasad45");

        System.out.println(sdata);

        System.out.println(sdata.get(1));
        System.out.println(sdata.contains("Bhagi"));
        System.out.println(sdata.replace(1,"Prasad","PrasadBAbar"));
        sdata.isEmpty();
        System.out.println("2 nd value"+sdata.get(2));

        System.out.println(sdata);
    }
}
