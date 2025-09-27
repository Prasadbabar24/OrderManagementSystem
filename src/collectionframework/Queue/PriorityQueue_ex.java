package collectionframework.Queue;

import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

public class PriorityQueue_ex {
    public static void main(String[] args) {
        PriorityQueue<Integer> data=new PriorityQueue<>();
        data.add(3);
        data.add(34);
        data.add(1);
        data.add(13);
        System.out.println(data);

        data.add(9);
        System.out.println(data.element());
        System.out.println(data.peek());
        System.out.println(data.poll());
        data.remove(13);
        System.out.println(data);

        Queue<Integer>data1=new PriorityQueue<>();
        data1.add(23);
        data1.add(45);

        PriorityQueue<Integer>data3=new PriorityQueue<>(Arrays.asList(1,3,5,6,7,8,9,55,34,66,65));
        System.out.println(data3);

    }
}
