package Strem8;

import java.util.Arrays;

public class EvenNoSum_learn {
    public static void main(String[] args) {
        // old approach we can se imperative approach
        int[] array = {1, 2, 3, 4, 5, 6, 7};
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] % 2 == 0) {
                sum += array[i];
            }
        }
        System.out.println(sum);

        //Stream
        int[] array2 = {1, 2, 3, 4, 5, 6, 7};
        int sum2= Arrays.stream(array2).filter(n -> n % 2 == 0).sum();
        System.out.println(sum2);
    }
}
