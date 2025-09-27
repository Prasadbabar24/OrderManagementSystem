package CollectionFrameworkAssignment;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Q1_SearchElement {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 2, 6, 7, 8, 3);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number to search: ");
        int searchNumber = scanner.nextInt();

        System.out.println("Element " + searchNumber + "  found : " + nums.contains(searchNumber));
    }
}
