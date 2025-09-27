package Strem8;

import java.util.*;

public class SumOfOddSquares {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        int sum = numbers.stream()
                .filter(n -> n % 2 != 0)     // Keep only odd numbers
                .map(n -> n * n)            // Square each number
                .mapToInt(Integer::intValue)
                .sum();                     // Sum the squares

        System.out.println("Sum of squares of odd numbers: " + sum);
    }
}
