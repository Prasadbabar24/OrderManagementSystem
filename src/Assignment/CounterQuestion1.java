package Assignment;


public class CounterQuestion1 {
    public static void main(String[] args) {
        Counter counter=new Counter(0);

        for (int i = 0; i < 1000; i++) {
            counter.incvalue(1 );
            counter.decvalue(1);
        }
        System.out.println("Final count value :"+counter.getvalue());
    }
}
