package collectionframework.List;

import java.util.Vector;

public class Vector_ex {
    public static void main(String[] args) {
        Vector<Integer>value=new Vector<>();
        value.add(1);
        value.add(2);
        value.add(3);
        value.add(5);
        System.out.println("Value :"+value);

        System.out.println(value.size());
       // System.out.println(value.removeAll(value));
        System.out.println(value.isEmpty());
        System.out.println(value);
    }
}
