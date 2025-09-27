package collectionframework.List;

import java.util.Stack;

public class Stack_ex {
    public static void main(String[] args) {
        Stack<String>names=new Stack<>();
        names.add("prasad");
        names.add("bhagya");
        names.add("rphit");
        names.add("virat");
        System.out.println("name "+names);

        System.out.println(names.peek());
        System.out.println(names.pop());
        System.out.println(names.push("Disha"));
        System.out.println(names.get(2));

        for (String name :names){
            System.out.println(name);
        }
    }
}
