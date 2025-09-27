package Assignment;

import java.math.BigInteger;

public class BigFactorial extends Thread {
    private int number;
    private BigInteger result;

    public BigFactorial(int number) {
        this.number = number;
        this.result = BigInteger.ONE; // 1 for initilized
    }

    @Override
    public void run() {
        for (int i = 1; i <= number; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
    }

    //getter
    public BigInteger getResult() {
        return result;
    }

    public static void main(String[] args)  {
        int num=5;

        BigFactorial factorial = new BigFactorial(num);

        factorial.start();

        try {
            factorial.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println(" the Factorial  " +  num  + " of a number is  :" + factorial.getResult());
    }
}
