package java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class oddeven {
    public static void main(String[] args) {







        List<Integer> listOfIntegers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> separatedNumbers = listOfIntegers.stream()
                .collect(Collectors.partitioningBy(i -> i % 2 == 0));

        System.out.println("Even Numbers: " + separatedNumbers.get(true));
        System.out.println("Odd Numbers: " + separatedNumbers.get(false));

    }
}
