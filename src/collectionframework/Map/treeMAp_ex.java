package collectionframework.Map;

import java.util.TreeMap;

public class treeMAp_ex {
    public static void main(String[] args) {
        TreeMap<Integer,String>sdata=new TreeMap<>();
        sdata.put(3,"bhagi");
        sdata.put(1,"prasad");
        sdata.put(2,"rohit");
        System.out.println(sdata);
        System.out.println(sdata.ceilingKey(6));

    }
}
