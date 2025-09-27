package Assignment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;

public class FactorsofNumber {
    public static int Factors(int a) {
        int factors = 0;
        for (int i = 1; i <= Math.sqrt(a); i++) {
            if (a % i == 0) {
                if (i == a / i) {
                    factors += 1;
                } else {
                    factors += 2;
                }
            }
        }
        return factors;
    }

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(6, 9, 4, 20, 10, 15));
        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                int factorA = Factors(a);
                int factorB = Factors(b);
                return Integer.compare(factorA, factorB);
            }
        });
        System.out.println("Sorted List based on Factors :");
        for (int no : list) {
            System.out.println(no + "(Factors : " + Factors(no) + ")");
        }
    }
}
