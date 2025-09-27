package CollectionFrameworkAssignment;

import java.util.*;

public class Q5_DuplicateElements {

    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 2, 6, 7, 8, 3);
        Set<Integer> seen = new HashSet<>(nums);
        Set<Integer> duplicates = new HashSet<>();

        for (Integer number : nums) {
            if (!seen.add(number)) {
                duplicates.add(number);
            }
        }

        System.out.println("Duplicate elements: " + duplicates);

    }
}
