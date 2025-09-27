import java.util.*;

public class NOofFactor {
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
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(10, 5, 20, 8));

        Collections.sort(list, new Comparator<Integer>() {
            @Override
            public int compare(Integer a, Integer b) {
                int factorsA = Factors(a);
                int factorsB = Factors(b);
                return Integer.compare(factorsA, factorsB);
            }
        });

        System.out.println("Sorted list based on number of factors:");
        for (int num : list) {
            System.out.println(num + " (factors: " + Factors(num) + ")");
        }
    }
}


