package collectionframework.Set;

import java.util.TreeSet;

public class TreeSet_ex {
    public static void main(String[] args) {
        TreeSet<Integer>no=new TreeSet<>();
        no.add(5);
        no.add(2);
        no.add(7);
        no.add(1);
        no.add(1);
        System.out.println("No :" + no);

        no.addLast(3);
        no.addFirst(10);
        System.out.println("No :" + no);
    }
}
