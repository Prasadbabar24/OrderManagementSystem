package Iterator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.ListIterator;

public class Listiterator_ex {
    public static void main(String[] args) {
        ArrayList<String>cities=new ArrayList<>(Arrays.asList("Shipur","jsp","miraj","sangli"));
        System.out.println("city :"+cities);

        ListIterator<String>Li=cities.listIterator();
        System.out.println("traverse using list iterator");

        System.out.println("Forword Traversal");
        while (Li.hasNext()){
            System.out.println(Li.next());
        }

        System.out.println("Backword Treaversal");
        while (Li.hasPrevious()){
            System.out.println(Li.previous());
        }
    }
}
