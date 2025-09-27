package CollectionFrameworkAssignment;

import java.util.*;

public class Q9_Duplicates {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 2, 6, 7, 8, 3);

        Set<Integer> set = new LinkedHashSet<>(nums);

        System.out.println("List after removing duplicates: " + set);
    }
}

