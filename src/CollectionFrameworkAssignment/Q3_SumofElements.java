package CollectionFrameworkAssignment;

import java.util.Arrays;
import java.util.List;

public class Q3_SumofElements {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 2, 6, 7, 8, 3);
        int sum = 0;
        for (int num : nums) {
            sum += num;
        }
        System.out.println("Sum Of Elements :" + sum);
    }
}
