package collectionframework.List;

import java.util.ArrayList;

public class Arraylist_ex {
    public static void main(String[] args) {
        ArrayList<Integer> rollno = new ArrayList<>();
        rollno.add(1);
        rollno.add(2);
        rollno.add(3);
        System.out.println("roll no :" + rollno);


        System.out.println(rollno.get(1));
        rollno.add(3, 4);
        rollno.remove(0);
        rollno.addFirst(10);
        rollno.addLast(20);
        rollno.contains(4);
        System.out.println("Modify :" + rollno);

        for (int value :rollno){
            System.out.println(value);
        }
    }
}
