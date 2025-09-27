package collectionframework.List;

import java.util.LinkedList;

public class Linkedlist_ex {
    public static void main(String[] args) {
        LinkedList<Integer>rollno=new LinkedList<>();
        rollno.add(1);
        rollno.add(2);
        rollno.add(3);
        System.out.println("roll no :"+rollno);

        System.out.println(rollno.getLast());
        rollno.pop();
        rollno.remove(1);
        rollno.addFirst(122);
        rollno.addLast(10);
        System.out.println(rollno);
        //rollno.clear();

        for (int no :rollno){
            System.out.println(no);
        }

        System.out.println(rollno);
    }
}
