package collectionframework.List;

import java.util.LinkedList;

public class LinkedListExample {
    public static void main(String[] args){
        LinkedList<String> tasks = new LinkedList<>();

        //Adding elements
        tasks.add("Read");
        tasks.add("Write");
        tasks.add("Exercise");

        //Adding elements at specified positions
        tasks.addFirst("Wake Up");
        tasks.addLast("Sleep");

        //Accessing elements at first
        System.out.println("First task is " + tasks.getFirst());

        // To iterate
        for(String task : tasks){
            System.out.println(task);
        }

        System.out.println("LinkedList : "+ tasks);

        // Removing Elements
        tasks.removeFirst();
        tasks.removeLast();

        System.out.println("After Removal : "+ tasks);
    }
}

