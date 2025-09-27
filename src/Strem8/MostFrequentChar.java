package Strem8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MostFrequentChar {
    public static void main(String[] args) {
        String input = "straemapiisawesome";

        // Step 1: Convert string to a stream of characters
        Character result = input.chars() // Converts String to IntStream (ASCII values)
                .mapToObj(c -> (char) c)      // Convert each int to a Character

                // Step 2: Group by each character and count their occurrences
                .collect(Collectors.groupingBy(
                        Function.identity(),     // group by character itself
                        Collectors.counting()    // count how many times each appears
                ))

                // Step 3: Find the entry with the max count
                .entrySet().stream()         // Convert Map to Stream of entries
                .max(Map.Entry.comparingByValue())  // Find max by value (count)
                .get()                        // Get the result (optional handling possible)

                // Step 4: Get only the character (key)
                .getKey();                    // Return the character with highest count

        System.out.println("Most frequent character: " + result);
    }
}

