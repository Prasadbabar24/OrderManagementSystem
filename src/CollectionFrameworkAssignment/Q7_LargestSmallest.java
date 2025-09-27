package CollectionFrameworkAssignment;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Q7_LargestSmallest {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 2, 6, 7, 8, 3);
        int max = Collections.max(nums);
        int min = Collections.min(nums);
        System.out.println("Smallest numbers :" + min);
        System.out.println("Largest numbers :" + max);

    }
}
