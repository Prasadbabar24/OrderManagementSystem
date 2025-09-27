package collectionframework.Set;

import java.util.LinkedHashSet;

public class LinkedHashset_ex {
    public static void main(String[] args) {
        LinkedHashSet<String> city = new LinkedHashSet<>();
        city.add("JSP");
        city.add("Shipur");
        city.add("kolhapur");
        city.add("Sangli");
        System.out.println("City :" + city);

        System.out.println(city.size());

        System.out.println(city.reversed());

        for (String name :city){
            System.out.println(name);
        }


    }
}
