package collectionframework.Queue;

import java.util.ArrayDeque;

public class ArrayDqeue_ex {
    public static void main(String[] args) {
        ArrayDeque<String>data=new ArrayDeque<>();
        data.add("prsad");
        data.add("awdg");
        data.add("bhagi");
        data.add("rohit");
        data.add("raj");
        System.out.println(data);

        System.out.println(data.offer("bhagi"));
        System.out.println(data.getFirst());
        System.out.println(data.peek());
        System.out.println(data.poll());

        data.getFirst();
        data.getLast();
        data.addFirst("ssss");
        data.addLast("wwww");

        for (String e :data){
            System.out.println(e);
        }

        data.removeLast();
    }
}
