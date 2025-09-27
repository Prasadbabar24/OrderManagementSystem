package Iterator;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorExample {
    public static void main(String[] args) {
        ArrayList<String> language = new ArrayList<>();
        language.add("python");
        language.add("java");
        language.add("c");
        language.add("javaScript");
        System.out.println("Languages :" + language);


        Iterator<String> code = language.iterator();

        // traverse the element using iterator
        System.out.println("traverse the element using iterator");

//        while (code.hasNext()){
//            System.out.println(code.next());
//        }


        while (code.hasNext()) {
            String element = code.next();
            System.out.println(element);

            //remove element using iterator
            if (element.equals("c")) {
                code.remove();
            }
        }
        System.out.println("Modified list :" + language);
    }
}
